class Solution {
    List<Integer> ans;
    Boolean []dp;
    int n;
    Set<Integer> vis;
    boolean dfs(int [][]g, int u){
        if(dp[u] != null ) return dp[u];

        if(g[u].length == 0){ 
            return dp[u] = true;
        }

        int count = 0;
        for(int next : g[u]){
            if(vis.add(next))
                if(dfs(g, next)) count++;
            vis.remove(next);
        }

        return dp[u]  = (count==g[u].length);
    }
    public List<Integer> eventualSafeNodes(int[][] graph) {
        ans = new ArrayList<>();
        n = graph.length;
        dp = new Boolean[n+1];
        vis = new HashSet<>();
        for(int i=0; i<n; i++) if(dfs(graph,i)) ans.add(i);

        // Collections.sort(ans);
        return ans;
    }
}