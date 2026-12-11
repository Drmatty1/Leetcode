class Solution {
    int m , n;
    int dfs(int [][]a, int i, int j){
        int original = a[i][j];
        a[i][j] = 0;

        int ans = original;

        for(int []d: new int[][]{{0,1},{0,-1},{1,0},{-1,0}}){
            int ni = i+d[0], nj = j+d[1];
            if(ni<0 || ni>=m || nj<0 || nj>=n || a[ni][nj]==0)
                continue;
            ans = Math.max(ans,original+dfs(a,ni,nj));
        }

        a[i][j] = original;

        return ans;
    }
    public int getMaximumGold(int[][] grid) {
        m = grid.length;
        n = grid[0].length;

        int ans = 0;
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] > 0){
                    ans = Math.max(ans,dfs(grid,i,j));
                }
            }
        }
        return ans;
    }
}