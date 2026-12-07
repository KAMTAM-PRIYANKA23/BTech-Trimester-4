package plagiarism.algorithms;

import plagiarism.datastructures.CustomLinkedList;

// Longest Common Subsequence: the longest sequence of words that
// appears in both documents IN THE SAME RELATIVE ORDER, but not
// necessarily consecutively. This is how we catch reordered or
// partially rearranged copying - plain word overlap (Jaccard)
// can't tell order apart, but LCS can.
public class LCS {

    public static int lcsLength(CustomLinkedList<String> tokensA, CustomLinkedList<String> tokensB) {
        String[] a = toArray(tokensA);
        String[] b = toArray(tokensB);
        int n = a.length;
        int m = b.length;

        // dp[i][j] = length of LCS between the first i words of a and first j words of b.
        int[][] dp = new int[n + 1][m + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (a[i - 1].equals(b[j - 1])) {
                    dp[i][j] = dp[i - 1][j - 1] + 1; // words match, extend the subsequence
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]); // take the better option
                }
            }
        }

        return dp[n][m];
    }

    // Expresses the LCS length as a fraction of the longer document's length,
    // giving a 0.0 to 1.0 similarity score.
        public static double lcsRatio(CustomLinkedList<String> tokensA, CustomLinkedList<String> tokensB) {
        int lcsLen = lcsLength(tokensA, tokensB);
        // Use the SHORTER document's length as the denominator, not the longer one.
        // This measures "what fraction of the smaller document's content was
        // found inside the other document" - the right question for plagiarism
        // checking, since a short student submission being fully contained in
        // a much longer reference source should still score as heavily copied.
        int shorterLen = Math.min(tokensA.size(), tokensB.size());
        if (shorterLen == 0) {
            return 0.0;
        }
        return (double) lcsLen / shorterLen;
    }

    // Converts our CustomLinkedList into a plain array so the DP table
    // can access any word in O(1) instead of walking the list each time.
    private static String[] toArray(CustomLinkedList<String> list) {
        String[] array = new String[list.size()];
        int i = 0;
        for (String word : list) {
            array[i++] = word;
        }
        return array;
    }
}