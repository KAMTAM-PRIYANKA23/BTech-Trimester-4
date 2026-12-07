package plagiarism_web.service;

import org.springframework.stereotype.Service;
import plagiarism.datastructures.CustomHashSet;
import plagiarism.datastructures.CustomLinkedList;
import plagiarism.model.Document;
import plagiarism.parser.TextNormalizer;
import plagiarism.parser.Tokenizer;

@Service
public class DocumentProcessor {

    public Document process(String fileName, String rawText) {

        Document document = new Document(fileName, rawText);

        String normalized =
                TextNormalizer.normalize(rawText);

        document.setNormalizedText(normalized);

        CustomLinkedList<String> tokens =
                Tokenizer.tokenize(normalized);

        document.setTokens(tokens);

        CustomHashSet<String> wordSet =
                new CustomHashSet<>();

        for (String word : tokens) {
            wordSet.add(word);
        }

        document.setWordSet(wordSet);

        return document;
    }
}
