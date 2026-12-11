class Solution {
    int m,n;
    boolean dfs(int [][]g1,  int [][]g2, int i, int j){
        if(g1[i][j]==0 && g2[i][j] == 1) return false;

        g2[i][j] = 0;
        boolean ans = true;
        for(int []d: new int[][]{{0,1},{0,-1},{1,0},{-1,0}}){
            int ni = i+d[0], nj = j+d[1];
            if(ni<0 || ni>=m || nj<0 || nj>=n || g2[ni][nj]==0)
                continue;
            ans &= dfs(g1,g2,ni,nj);
        }
        return ans;
    }
    public int countSubIslands(int[][] grid1, int[][] grid2) {
        m = grid1.length;
        n = grid1[0].length;
        int ans =0;
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid2[i][j]==1 && grid1[i][j] == 1){
                    ans += dfs(grid1,grid2,i,j)?1:0;
                }
            }
        }
        return ans;
    }
}