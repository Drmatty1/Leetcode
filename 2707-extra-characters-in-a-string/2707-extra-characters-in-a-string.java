class Solution {
    public int minExtraChar(String s, String[] dictionary) {
        Set<String> set = new HashSet<>(Arrays.asList(dictionary));

        int n = s.length();
        int[] dp = new int[n + 1];

        for (int i = 1; i <= n; i++) {

            // Choice 1: Current character is extra.
            dp[i] = dp[i - 1] + 1;

            // Choice 2: Find a dictionary word ending at i-1.
            for (int j = 0; j < i; j++) {

                String sub = s.substring(j, i);

                if (set.contains(sub)) {
                    dp[i] = Math.min(dp[i], dp[j]);
                }
            }
        }

        return dp[n];
    }
}