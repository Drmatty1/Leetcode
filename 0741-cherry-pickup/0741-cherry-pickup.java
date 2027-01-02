class Solution {
    public int cherryPickup(int[][] grid) {

        int n = grid.length;
        int NEG = -1000000;

        // dp[k][r1][r2]
        int[][][] dp = new int[2 * n - 1][n][n];

        for (int[][] layer : dp) {
            for (int[] row : layer) {
                Arrays.fill(row, NEG);
            }
        }

        // Both persons start at (0, 0)
        dp[0][0][0] = grid[0][0];

        for (int k = 1; k < 2 * n - 1; k++) {

            int low = Math.max(0, k - n + 1);
            int high = Math.min(n - 1, k);

            for (int r1 = low; r1 <= high; r1++) {

                int c1 = k - r1;

                if (grid[r1][c1] == -1) continue;

                for (int r2 = low; r2 <= high; r2++) {

                    int c2 = k - r2;

                    if (grid[r2][c2] == -1) continue;

                    int best = NEG;

                    // 1. Both came from LEFT
                    // Previous: (r1, c1-1), (r2, c2-1)
                    if (c1 > 0 && c2 > 0)
                        best = Math.max(best, dp[k-1][r1][r2]);

                    // 2. Person 1 from ABOVE, Person 2 from LEFT
                    // Previous: (r1-1, c1), (r2, c2-1)
                    if (r1 > 0 && c2 > 0)
                        best = Math.max(best, dp[k-1][r1-1][r2]);

                    // 3. Person 1 from LEFT, Person 2 from ABOVE
                    // Previous: (r1, c1-1), (r2-1, c2)
                    if (c1 > 0 && r2 > 0)
                        best = Math.max(best, dp[k-1][r1][r2-1]);

                    // 4. Both came from ABOVE
                    // Previous: (r1-1, c1), (r2-1, c2)
                    if (r1 > 0 && r2 > 0)
                        best = Math.max(best, dp[k-1][r1-1][r2-1]);

                    if (best == NEG) continue;

                    // Collect cherries from both current positions
                    int cherries = grid[r1][c1];

                    // Avoid counting the same cell twice
                    if (r1 != r2)
                        cherries += grid[r2][c2];

                    dp[k][r1][r2] = best + cherries;
                }
            }
        }

        return Math.max(0, dp[2*n-2][n-1][n-1]);
    }
}