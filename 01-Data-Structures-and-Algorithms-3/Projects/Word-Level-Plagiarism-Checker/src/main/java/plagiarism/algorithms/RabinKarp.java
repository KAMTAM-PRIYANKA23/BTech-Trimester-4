package plagiarism.algorithms;

import plagiarism.datastructures.CustomLinkedList;

// Finds exact occurrences of a phrase (pattern) inside a larger text,
// using a rolling hash so each shift is checked in roughly O(1) time
// instead of re-comparing the whole pattern character by character.
public class RabinKarp {

    private static final int BASE = 256;             // number of possible characters
    private static final int MODULUS = 1000000007;    // large prime, reduces hash collisions

    public static CustomLinkedList<Integer> search(String text, String pattern) {
        CustomLinkedList<Integer> matches = new CustomLinkedList<>();

        int n = text.length();
        int m = pattern.length();
        if (m == 0 || n < m) {
            return matches;
        }

        long patternHash = 0;
        long textHash = 0;
        long highestPower = 1; // BASE^(m-1) % MODULUS, needed to remove the leading character later

        for (int i = 0; i < m - 1; i++) {
            highestPower = (highestPower * BASE) % MODULUS;
        }

        // Build the initial hash for the pattern and for the first window of text.
        for (int i = 0; i < m; i++) {
            patternHash = (BASE * patternHash + pattern.charAt(i)) % MODULUS;
            textHash = (BASE * textHash + text.charAt(i)) % MODULUS;
        }

        for (int i = 0; i <= n - m; i++) {
            // Only do a full character-by-character check when the hashes match,
            // since two genuinely different strings almost never share a hash.
            if (patternHash == textHash) {
                if (text.substring(i, i + m).equals(pattern)) {
                    matches.add(i);
                }
            }

            // Slide the window one character to the right:
            // remove the leading character's contribution, shift left,
            // then add the new trailing character.
            if (i < n - m) {
                textHash = (BASE * (textHash - text.charAt(i) * highestPower) + text.charAt(i + m)) % MODULUS;
                if (textHash < 0) {
                    textHash += MODULUS;
                }
            }
        }

        return matches;
    }
}