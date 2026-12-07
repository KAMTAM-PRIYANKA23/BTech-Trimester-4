package plagiarism.parser;

import plagiarism.datastructures.CustomLinkedList;

// Splits normalized text into a list of individual words.
public class Tokenizer {

    public static CustomLinkedList<String> tokenize(String normalizedText) {
        CustomLinkedList<String> tokens = new CustomLinkedList<>();
        if (normalizedText == null || normalizedText.isEmpty()) {
            return tokens;
        }

        String[] words = normalizedText.split(" ");
        for (String word : words) {
            if (!word.isEmpty()) {
                tokens.add(word);
            }
        }
        return tokens;
    }
}