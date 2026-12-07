package plagiarism.detector;

import plagiarism.model.Document;
import plagiarism.model.MatchResult;
import plagiarism.datastructures.CustomLinkedList;
import plagiarism.datastructures.CustomMaxHeap;
import plagiarism.algorithms.RabinKarp;
import plagiarism.similarity.SimilarityScorer;
import plagiarism.utils.SynonymDictionary;
import plagiarism.parser.TextNormalizer;

import java.util.Comparator;

// Orchestrates the full detection pipeline: scores the input document
// against every corpus document, classifies the type of match, finds
// a representative snippet of WHAT matched, and returns sources ranked
// from most similar to least similar.
public class PlagiarismDetector {

    private SynonymDictionary dictionary;

    public PlagiarismDetector(SynonymDictionary dictionary) {
        this.dictionary = dictionary;
    }

    public CustomLinkedList<MatchResult> analyze(Document input, CustomLinkedList<Document> corpusDocs) {

        Comparator<MatchResult> byPercentage =
                (a, b) -> Double.compare(a.getSimilarityPercentage(), b.getSimilarityPercentage());

        CustomMaxHeap<MatchResult> heap = new CustomMaxHeap<>(Math.max(corpusDocs.size(), 1), byPercentage);

        for (Document corpusDoc : corpusDocs) {
            SimilarityScorer.ScoreBreakdown scores = SimilarityScorer.calculate(input, corpusDoc, dictionary);
            ExactMatchInfo exactInfo = findExactMatches(input, corpusDoc);

            String matchType = classifyMatch(exactInfo, scores);
            double percentage = scores.finalScore * 100;

            if (exactInfo.count > 0 && percentage < 70) {
                percentage = 70 + (scores.finalScore * 30);
            }

            String snippet = buildSnippet(matchType, exactInfo, input, corpusDoc);

            heap.insert(new MatchResult(corpusDoc.getFileName(), matchType, percentage, snippet));
        }

        CustomLinkedList<MatchResult> ranked = new CustomLinkedList<>();
        while (!heap.isEmpty()) {
            ranked.add(heap.extractMax());
        }
        return ranked;
    }

    private String classifyMatch(ExactMatchInfo exactInfo, SimilarityScorer.ScoreBreakdown scores) {
        boolean isPredominantlyExact = exactInfo.totalSentences > 0
                && ((double) exactInfo.count / exactInfo.totalSentences) >= 0.75;

        if (exactInfo.count > 0 && isPredominantlyExact) {
            return "Exact Match";
        }
        // Two or more genuine dictionary-synonym substitutions is solid,
        // direct evidence of paraphrasing.
        if (scores.synonymHitCount >= 2) {
            return "Possible Paraphrase";
        }
        if (scores.lcsRatio >= 0.35 && scores.plainJaccard >= 0.4) {
            return "Reordered Words";
        }
        if (exactInfo.count > 0) {
            return "Exact Match";
        }
        if (scores.finalScore >= 0.2) {
            return "Partial Similarity";
        }
        return "Low / No Match";
    }

    // Small container to carry both the count of exact matches, total sentences,
    // and the actual text of the first one found, so we can show it later.
    private static class ExactMatchInfo {
        int count;
        int totalSentences;
        String firstMatchedSentence;
    }

    private ExactMatchInfo findExactMatches(Document input, Document corpus) {
        ExactMatchInfo info = new ExactMatchInfo();
        String[] sentences = input.getRawText().split("[.!?]");

        for (String sentence : sentences) {
            String trimmedRaw = sentence.trim();
            String normalized = TextNormalizer.normalize(sentence);
            if (normalized.length() < 5) continue;
            info.totalSentences++;

            CustomLinkedList<Integer> positions = RabinKarp.search(corpus.getNormalizedText(), normalized);
            if (positions.size() > 0) {
                info.count++;
                if (info.firstMatchedSentence == null) {
                    info.firstMatchedSentence = trimmedRaw;
                }
            }
        }
        return info;
    }

    // Builds a short, human-readable explanation of what actually matched,
    // so the report can show evidence rather than just a number.
    private String buildSnippet(String matchType, ExactMatchInfo exactInfo, Document input, Document corpus) {
        if ("Exact Match".equals(matchType) && exactInfo.firstMatchedSentence != null) {
            String snippet = exactInfo.firstMatchedSentence;
            if (snippet.length() > 100) {
                snippet = snippet.substring(0, 100) + "...";
            }
            return "\"" + snippet + "\"";
        }

        if ("Low / No Match".equals(matchType)) {
            return "(no significant overlap found)";
        }

        // For reordered/paraphrase/partial, list a few shared words as evidence
        // instead of a full sentence, since there is no single matching sentence.
        CustomLinkedList<String> sharedWords = new CustomLinkedList<>();
        for (String word : input.getWordSet().elements()) {
            if (corpus.getWordSet().contains(word) && word.length() > 3) {
                sharedWords.add(word);
                if (sharedWords.size() >= 6) break;
            }
        }

        if (sharedWords.isEmpty()) {
            return "(overlap limited to common connector words)";
        }

        StringBuilder sb = new StringBuilder("Shared key words: ");
        for (int i = 0; i < sharedWords.size(); i++) {
            sb.append(sharedWords.get(i));
            if (i < sharedWords.size() - 1) sb.append(", ");
        }
        return sb.toString();
    }
}