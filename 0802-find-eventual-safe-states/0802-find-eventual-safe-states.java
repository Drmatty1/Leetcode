class Solution {

    List<Integer> ans;
    Boolean []dp;
    int n;
    Set<Integer> vis;
    boolean dfs1(int [][]g, int u){
        if(dp[u] != null ) return dp[u];

        if(g[u].length == 0){ 
            return dp[u] = true;
        }

        int count = 0;
        for(int next : g[u]){
            if(vis.add(next))
                if(dfs1(g, next)) count++;
            vis.remove(next);
        }

        return dp[u]  = (count==g[u].length);
    }
    List<Integer> sol1(int[][] graph) {
        ans = new ArrayList<>();
        n = graph.length;
        dp = new Boolean[n+1];
        vis = new HashSet<>();
        for(int i=0; i<n; i++) if(dfs1(graph,i)) ans.add(i);

        return ans;
    }


    int[] state;
    boolean dfs(int[][] graph, int u) {

        // Currently in recursion path OR already unsafe
        if (state[u] == 1 || state[u] == 3) {
            return false;
        }

        // Already confirmed safe
        if (state[u] == 2) {
            return true;
        }

        state[u] = 1;

        for (int next : graph[u]) {

            if (!dfs(graph, next)) {
                state[u] = 3;
                return false;
            }
        }

        // All neighbors are safe
        state[u] = 2;

        return true;
    }
    public List<Integer> eventualSafeNodes(int[][] graph) {

        int n = graph.length;

        state = new int[n];

        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            if (dfs(graph, i)) {
                ans.add(i);
            }
        }

        return ans;
    }

}