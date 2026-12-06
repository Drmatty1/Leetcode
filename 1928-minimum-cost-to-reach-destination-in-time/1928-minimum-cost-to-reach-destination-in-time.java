class Solution {
    private int inf = (int)1e9;
    public int minCost(int maxTime, int[][] edges, int[] passingFees) {
        int n = passingFees.length;

        List<List<int[]>> adj = new ArrayList<>();
        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }
        for(int []e: edges){
            int u = e[0], v = e[1], w = e[2];
            adj.get(u).add(new int[]{v,w});
            adj.get(v).add(new int[]{u,w});
        }

        int [][]cost = new int[n][maxTime+1];
        for(int i=0; i<n; i++) Arrays.fill(cost[i],inf);

        cost[0][0] = passingFees[0];
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b)-> a[2]-b[2]
        );

        pq.add(new int[]{0,0,cost[0][0]});
        while(!pq.isEmpty()){
            int []curr = pq.poll();
            int u = curr[0], t = curr[1], c = curr[2];

            if(t > maxTime) continue;
            if(u == n-1) return c;

            if(c > cost[u][t]) continue;

            for(int []nbh : adj.get(u)){
                int v = nbh[0], w = nbh[1];
                int newCost = c + passingFees[v];

                if(t+w > maxTime) continue;

                if(newCost < cost[v][t+w]){
                    pq.add(new int[]{v,t+w,newCost});
                    cost[v][t+w] = newCost;
                }
            }
        }

        return -1;
    }
}