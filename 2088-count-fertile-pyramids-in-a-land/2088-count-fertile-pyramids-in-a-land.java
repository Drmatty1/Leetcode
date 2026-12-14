class Solution {
    int ans = 0;
    void sol(int [][]dp){
        int m = dp.length, n = dp[0].length;

        for(int i=1; i<m; i++){
            for(int j=1; j<n-1; j++){

                if(dp[i][j] == 1 && dp[i-1][j] >= 1){
                    int h = Math.min(dp[i-1][j-1],dp[i-1][j+1]);
                    dp[i][j] = h+1;
                    ans += h;
                }
            }
        }
    }

    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int [][]dp = new int[m][n];

        for (int i = 0; i <m; i++){
            dp[i] = grid[i].clone();
        }
        sol(dp);

        for (int i = 0; i <m; i++){
            dp[i] = grid[m-i-1].clone();
        }
        sol(dp);

        return ans;
    }
}