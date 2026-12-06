class Solution {

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        // Build graph and calculate out - in
        for (int[] p : pairs) {

            int u = p[0];
            int v = p[1];

            adj.computeIfAbsent(u,
                k -> new ArrayDeque<>()).add(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        // Hierholzer's algorithm
        Deque<Integer> st = new ArrayDeque<>();
        List<Integer> path = new ArrayList<>();

        st.push(start);

        while (!st.isEmpty()) {

            int u = st.peek();

            if (adj.containsKey(u) && !adj.get(u).isEmpty()) {

                int v = adj.get(u).removeLast();
                st.push(v);

            } else {

                path.add(st.pop());
            }
        }

        // Reverse the path
        Collections.reverse(path);

        // Convert nodes into pairs
        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }
}