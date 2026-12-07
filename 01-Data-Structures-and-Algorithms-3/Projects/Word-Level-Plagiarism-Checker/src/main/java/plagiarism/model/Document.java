package plagiarism.model;

import plagiarism.datastructures.CustomLinkedList;
import plagiarism.datastructures.CustomHashSet;

// Holds everything we know about one document as it moves through
// the pipeline: its raw text, cleaned text, word list, and word set.
public class Document {

    private String fileName;
    private String rawText;
    private String normalizedText;
    private CustomLinkedList<String> tokens;
    private CustomHashSet<String> wordSet;

    public Document(String fileName, String rawText) {
        this.fileName = fileName;
        this.rawText = rawText;
    }

    public String getFileName() {
        return fileName;
    }

    public String getRawText() {
        return rawText;
    }

    public String getNormalizedText() {
        return normalizedText;
    }

    public void setNormalizedText(String normalizedText) {
        this.normalizedText = normalizedText;
    }

    public CustomLinkedList<String> getTokens() {
        return tokens;
    }

    public void setTokens(CustomLinkedList<String> tokens) {
        this.tokens = tokens;
    }

    public CustomHashSet<String> getWordSet() {
        return wordSet;
    }

    public void setWordSet(CustomHashSet<String> wordSet) {
        this.wordSet = wordSet;
    }
}