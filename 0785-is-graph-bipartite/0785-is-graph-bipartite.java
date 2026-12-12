class Solution {
    int n;
    Boolean []dp ;
    boolean dfs(int [][]a, int i, boolean color){
        
        dp[i] = color;
        boolean ans = true;
        for(int next : a[i]){
            if(dp[next] != null ){
                if(dp[next] == color) return false;
                continue;
            }

            ans &= dfs(a, next, !color);
        }
        return ans;
    }
    public boolean isBipartite(int[][] graph) {
        n = graph.length;
        dp = new Boolean[n];

        boolean ans = true;
        for(int i=0; i<n; i++) 
            if(dp[i]==null) ans &= dfs(graph, i, true);

        return ans;
    }
}