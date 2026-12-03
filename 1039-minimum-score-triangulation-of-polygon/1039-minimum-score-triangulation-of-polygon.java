class Solution {
    int [][]dp;
    int sol(int []a, int i, int j){
        if( j-i < 2) return 0;
        if(dp[i][j] != -1) return dp[i][j];
        int ans = Integer.MAX_VALUE;
        for(int k=i+1; k<j; k++){
            int temp = a[i]*a[j]*a[k] + sol(a,i,k)+sol(a,k,j);
            ans = Math.min(ans,temp);
        }

        return dp[i][j] = ans;
    }
    public int minScoreTriangulation(int[] values) {
        int n = values.length;
        dp = new int[n][n];
        for(int i=0; i<n; i++) Arrays.fill(dp[i],-1);
        return sol(values,0,n-1);
    }
}