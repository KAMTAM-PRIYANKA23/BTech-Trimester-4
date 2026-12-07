package plagiarism.utils;

import plagiarism.datastructures.CustomHashTable;
import plagiarism.datastructures.CustomHashSet;
import plagiarism.datastructures.CustomLinkedList;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

// Loads a local synonym file (word:syn1,syn2,syn3 per line) into our
// own hash table, and lets us check whether two words are synonyms.
// This is how we detect paraphrasing without any external NLP library.
public class SynonymDictionary {

    private CustomHashTable<String, CustomHashSet<String>> synonymMap;

    public SynonymDictionary() {
        synonymMap = new CustomHashTable<>();
    }

    public void loadFromFile(String path) throws IOException {
        List<String> lines = Files.readAllLines(Path.of(path));

        for (String line : lines) {
            line = line.trim();
            if (line.isEmpty() || !line.contains(":")) {
                continue;
            }

            String[] parts = line.split(":");
            if (parts.length < 2) {
                continue;
            }

            String mainWord = parts[0].trim().toLowerCase();
            String[] synonymWords = parts[1].split(",");

            // Build the full group: the main word plus all its synonyms.
            CustomLinkedList<String> group = new CustomLinkedList<>();
            group.add(mainWord);
            for (String syn : synonymWords) {
                String cleaned = syn.trim().toLowerCase();
                if (!cleaned.isEmpty()) {
                    group.add(cleaned);
                }
            }

            // Every word in the group is a synonym of every OTHER word in the group.
            // Example: quick:fast,rapid means quick<->fast, quick<->rapid, fast<->rapid.
            for (String word : group) {
                CustomHashSet<String> relatedWords = synonymMap.get(word);
                if (relatedWords == null) {
                    relatedWords = new CustomHashSet<>();
                }
                for (String other : group) {
                    if (!other.equals(word)) {
                        relatedWords.add(other);
                    }
                }
                synonymMap.put(word, relatedWords);
            }
        }
    }

    public boolean areSynonyms(String wordA, String wordB) {
        CustomHashSet<String> relatedWords = synonymMap.get(wordA);
        if (relatedWords == null) {
            return false;
        }
        return relatedWords.contains(wordB);
    }

    public int size() {
        return synonymMap.size();
    }
}