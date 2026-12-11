class Solution {
    List<Integer> ans;
    Boolean []dp;
    int n;
    Set<Integer> vis;
    boolean dfs(int [][]g, int u){
        if(dp[u] != null ) return dp[u];

        if(g[u].length == 0){ 
            ans.add(u);
            return dp[u] = true;
        }

        int count = 0;
        for(int next : g[u]){
            if(vis.add(next))
                if(dfs(g, next)) count++;
            vis.remove(next);
        }

        dp[u]  = (count==g[u].length);
        if(dp[u]) ans.add(u);

        return dp[u] ;
    }
    public List<Integer> eventualSafeNodes(int[][] graph) {
        ans = new ArrayList<>();
        n = graph.length;
        dp = new Boolean[n+1];
        vis = new HashSet<>();
        for(int i=0; i<n; i++) dfs(graph,i);

        Collections.sort(ans);
        return ans;
    }
}