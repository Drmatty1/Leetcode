class Solution {
    int[][][] dp;

    public boolean isScramble(String s1, String s2) {
        int n = s1.length();

        if (n != s2.length()) return false;

        dp = new int[n][n][n + 1];

        return solve(s1, s2, 0, 0, n);
    }

    // Can s1[i ... i+len-1] be scrambled into
    // s2[j ... j+len-1]?
    boolean solve(String s1, String s2, int i, int j, int len) {

        // Already equal
        if (s1.substring(i, i + len)
              .equals(s2.substring(j, j + len))) {
            return true;
        }

        // Check memoization
        if (dp[i][j][len] != 0) {
            return dp[i][j][len] == 1;
        }

        // Try every possible split
        for (int k = 1; k < len; k++) {

            // Case 1: No swapping
            boolean noSwap =
                solve(s1, s2, i, j, k) &&
                solve(s1, s2, i + k, j + k, len - k);

            // Case 2: Swapping
            boolean swap =
                solve(s1, s2, i, j + len - k, k) &&
                solve(s1, s2, i + k, j, len - k);

            if (noSwap || swap) {
                dp[i][j][len] = 1;
                return true;
            }
        }

        dp[i][j][len] = -1;
        return false;
    }
}