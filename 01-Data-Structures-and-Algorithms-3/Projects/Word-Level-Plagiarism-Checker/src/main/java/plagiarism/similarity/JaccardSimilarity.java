package plagiarism.similarity;

import plagiarism.datastructures.CustomHashSet;

// Jaccard similarity = size of intersection / size of union.
// It measures vocabulary overlap between two documents regardless
// of word order, which is exactly what we need to catch reordered
// or reworded copying, not just exact copies.
public class JaccardSimilarity {

    public static double calculate(CustomHashSet<String> setA, CustomHashSet<String> setB) {
        int intersectionCount = 0;
        for (String word : setA.elements()) {
            if (setB.contains(word)) {
                intersectionCount++;
            }
        }

        int unionCount = setA.size() + setB.size() - intersectionCount;
        if (unionCount == 0) {
            return 0.0;
        }

        return (double) intersectionCount / unionCount;
    }
}