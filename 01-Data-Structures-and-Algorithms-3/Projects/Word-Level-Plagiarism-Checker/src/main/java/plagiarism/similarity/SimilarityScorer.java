package plagiarism.similarity;

import plagiarism.model.Document;
import plagiarism.datastructures.CustomHashSet;
import plagiarism.algorithms.LCS;
import plagiarism.algorithms.EditDistance;
import plagiarism.utils.SynonymDictionary;

// Combines multiple similarity signals into one final score, and keeps
// each individual signal available so we can explain/classify the match.
public class SimilarityScorer {

    public static class ScoreBreakdown {
        public double plainJaccard;
        public double synonymAdjustedJaccard;
        public double lcsRatio;
        public double finalScore;
        // Count of words that matched a DICTIONARY synonym specifically
        // (not a near-spelling guess). This is direct evidence of
        // paraphrasing, used for classification instead of a fuzzy
        // score-difference comparison.
        public int synonymHitCount;
    }

    public static ScoreBreakdown calculate(Document input, Document corpus, SynonymDictionary dictionary) {
        ScoreBreakdown result = new ScoreBreakdown();

        result.plainJaccard = JaccardSimilarity.calculate(input.getWordSet(), corpus.getWordSet());
        result.synonymAdjustedJaccard = synonymAwareJaccard(input, corpus, dictionary);
        result.lcsRatio = LCS.lcsRatio(input.getTokens(), corpus.getTokens());
        result.synonymHitCount = countPureSynonymHits(input, corpus, dictionary);

        result.finalScore = (0.4 * result.synonymAdjustedJaccard) + (0.6 * result.lcsRatio);

        return result;
    }

    // Same idea as Jaccard similarity, but two words also count as a "match"
    // if they are synonyms of each other, or spelled very similarly.
    private static double synonymAwareJaccard(Document input, Document corpus, SynonymDictionary dictionary) {
        CustomHashSet<String> inputWords = input.getWordSet();
        CustomHashSet<String> corpusWords = corpus.getWordSet();

        int matchCount = 0;
        for (String word : inputWords.elements()) {
            if (corpusWords.contains(word)) {
                matchCount++;
                continue;
            }
            boolean relatedWordFound = false;
            for (String corpusWord : corpusWords.elements()) {
                boolean synonymMatch = dictionary.areSynonyms(word, corpusWord);
                // Only trust edit-distance "closeness" for longer, more distinctive
                // words. Short common words (is, for, and, a...) can accidentally
                // look "close" to unrelated short words, causing false positives.
                boolean spellingMatch = word.length() >= 5 && corpusWord.length() >= 5
                        && EditDistance.isCloseMatch(word, corpusWord);
                if (synonymMatch || spellingMatch) {
                    relatedWordFound = true;
                    break;
                }
            }
            if (relatedWordFound) {
                matchCount++;
            }
        }

        int unionEstimate = inputWords.size() + corpusWords.size() - matchCount;
        if (unionEstimate <= 0) {
            return 0.0;
        }
        return (double) matchCount / unionEstimate;
    }

    // Counts words that matched via the SYNONYM DICTIONARY specifically
    // (word was NOT identical, but IS a listed synonym of a corpus word).
    // This deliberately excludes edit-distance "closeness" matches, since
    // we want a clean, direct signal of intentional word substitution.
    private static int countPureSynonymHits(Document input, Document corpus, SynonymDictionary dictionary) {
        CustomHashSet<String> inputWords = input.getWordSet();
        CustomHashSet<String> corpusWords = corpus.getWordSet();

        int hits = 0;
        for (String word : inputWords.elements()) {
            if (corpusWords.contains(word)) {
                continue; // identical word - that's exact overlap, not a substitution
            }
            for (String corpusWord : corpusWords.elements()) {
                if (dictionary.areSynonyms(word, corpusWord)) {
                    hits++;
                    break;
                }
            }
        }
        return hits;
    }
}