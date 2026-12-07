package plagiarism.algorithms;

// Levenshtein edit distance: the minimum number of single-character
// insertions, deletions, or substitutions needed to turn one word
// into another. We use this to catch near-spelling variants that
// a plain equality check would miss (e.g. "organize" vs "organized").
public class EditDistance {

    public static int calculate(String wordA, String wordB) {
        int n = wordA.length();
        int m = wordB.length();

        int[][] dp = new int[n + 1][m + 1];

        // Base cases: turning an empty string into wordB (or vice versa)
        // costs one insertion/deletion per character.
        for (int i = 0; i <= n; i++) dp[i][0] = i;
        for (int j = 0; j <= m; j++) dp[0][j] = j;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (wordA.charAt(i - 1) == wordB.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1]; // characters match, no extra cost
                } else {
                    int substitute = dp[i - 1][j - 1];
                    int insert = dp[i][j - 1];
                    int delete = dp[i - 1][j];
                    dp[i][j] = 1 + Math.min(substitute, Math.min(insert, delete));
                }
            }
        }

        return dp[n][m];
    }

    // Decides whether two words are "close enough" to count as a near-match,
    // using a threshold that scales with word length (short words tolerate
    // less difference than long words).
    public static boolean isCloseMatch(String wordA, String wordB) {
        int distance = calculate(wordA, wordB);
        if (distance == 0) {
            return false; // identical words are handled by exact matching already
        }
        int longerLength = Math.max(wordA.length(), wordB.length());
        int threshold = (longerLength <= 4) ? 1 : 2;
        return distance <= threshold;
    }
}