
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] pre = new int[n];

        for (int[] e : edges) {
            pre[e[1]] |= (1 << e[0]);
        }

        int total = 1 << n;

        int[] dp = new int[total];
        Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == -1) continue;

            int pos = Integer.bitCount(mask) + 1;

            // Try every node
            for (int v = 0; v < n; v++) {

                int bit = 1 << v;

                // Already processed
                if ((mask & bit) != 0) continue;

                // Check if all prerequisites are processed
                if ((mask & pre[v]) != pre[v]) continue;

                int next = mask | bit;

                dp[next] = Math.max(
                    dp[next],
                    dp[mask] + pos * score[v]
                );
            }
        }

        return dp[total - 1];
    }
}
