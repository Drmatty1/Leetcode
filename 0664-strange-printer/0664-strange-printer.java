class Solution {
    public int strangePrinter(String s) {
       // 1. Compress consecutive duplicate characters (e.g., "aaabbb" -> "ab")
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (i == 0 || s.charAt(i) != s.charAt(i - 1)) {
                sb.append(s.charAt(i));
            }
        }
        String clean = sb.toString();
        int n = clean.length();

        // dp[i][j] = minimum turns to print substring clean[i..j]
        int[][] dp = new int[n][n];

        // Base case: single character always takes 1 turn
        for (int i = 0; i < n; i++) {
            dp[i][i] = 1;
        }

        // Fill DP table from shorter substrings to longer ones
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                int j = i + len - 1;

                // Option 1: Print clean[i] alone in 1 turn, then print clean[i+1..j]
                dp[i][j] = 1 + dp[i + 1][j];

                // Option 2: Stretch clean[i]'s stroke to cover matching clean[k] for free
                for (int k = i + 1; k <= j; k++) {
                    if (clean.charAt(k) == clean.charAt(i)) {
                        int right = (k + 1 <= j) ? dp[k + 1][j] : 0;
                        dp[i][j] = Math.min(dp[i][j], dp[i][k - 1] + right);
                    }
                }
            }
        }

        return dp[0][n - 1]; 
    }
}