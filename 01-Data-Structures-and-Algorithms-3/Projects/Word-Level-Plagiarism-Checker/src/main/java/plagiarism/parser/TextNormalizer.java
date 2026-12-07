package plagiarism.parser;

// Cleans up raw text so that "Data," "data" and "DATA" are all
// treated as the same word during comparison.
public class TextNormalizer {

    public static String normalize(String text) {
        String lower = text.toLowerCase();

        // Replace anything that isn't a letter, digit, or whitespace with a space.
        String cleaned = lower.replaceAll("[^a-z0-9\\s]", " ");

        // Collapse multiple spaces into a single space.
        String collapsed = cleaned.replaceAll("\\s+", " ").trim();

        return collapsed;
    }
}