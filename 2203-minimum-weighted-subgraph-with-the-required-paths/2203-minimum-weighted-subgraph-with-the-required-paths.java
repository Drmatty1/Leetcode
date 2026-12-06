class Solution {

    private long INF = Long.MAX_VALUE / 4;

    private long[] dijkstra(
        int n,
        List<List<long[]>> adj,
        int src
    ) {

        long[] dist = new long[n];
        Arrays.fill(dist, INF);

        PriorityQueue<long[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(a[1], b[1])
        );

        dist[src] = 0;
        pq.offer(new long[]{src, 0});

        while (!pq.isEmpty()) {

            long[] curr = pq.poll();

            int u = (int) curr[0];
            long d = curr[1];

            if (d != dist[u]) continue;

            for (long[] e : adj.get(u)) {

                int v = (int) e[0];
                long w = e[1];

                if (d + w < dist[v]) {

                    dist[v] = d + w;
                    pq.offer(new long[]{v, dist[v]});
                }
            }
        }

        return dist;
    }

    public long minimumWeight(
        int n,
        int[][] edges,
        int src1,
        int src2,
        int dest
    ) {

        List<List<long[]>> adj = new ArrayList<>();
        List<List<long[]>> rev = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
            rev.add(new ArrayList<>());
        }

        for (int[] e : edges) {

            int u = e[0];
            int v = e[1];
            int w = e[2];

            adj.get(u).add(new long[]{v, w});
            rev.get(v).add(new long[]{u, w});
        }

        // Three Dijkstra runs
        long[] d1 = dijkstra(n, adj, src1);
        long[] d2 = dijkstra(n, adj, src2);
        long[] d3 = dijkstra(n, rev, dest);

        long ans = INF;

        // Try every node as the meeting point
        for (int i = 0; i < n; i++) {

            if (d1[i] == INF ||
                d2[i] == INF ||
                d3[i] == INF) {
                continue;
            }

            ans = Math.min(
                ans,
                d1[i] + d2[i] + d3[i]
            );
        }

        return ans == INF ? -1 : ans;
    }
}