
class Solution {

    int[][] h, state;
    int m, n;

    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        h = heights;
        m = h.length;
        n = h[0].length;

        state = new int[m][n];

        List<List<Integer>> res = new ArrayList<>();

        // Pacific: Left and Top boundaries
        for (int i = 0; i < m; i++) {
            dfs(i, 0, 1, 0, res);
        }

        for (int j = 0; j < n; j++) {
            dfs(0, j, 1, 0, res);
        }

        // Atlantic: Right and Bottom boundaries
        for (int i = 0; i < m; i++) {
            dfs(i, n - 1, 2, 0, res);
        }

        for (int j = 0; j < n; j++) {
            dfs(m - 1, j, 2, 0, res);
        }

        return res;
    }

    void dfs(int r, int c, int mask, int prev,
             List<List<Integer>> res) {

        if (r < 0 || r >= m || c < 0 || c >= n ||
            (state[r][c] & mask) != 0 ||
            h[r][c] < prev) {
            return;
        }

        state[r][c] |= mask;

        // Both oceans can reach this cell
        if (state[r][c] == 3) {
            res.add(Arrays.asList(r, c));
        }

        int curr = h[r][c];

        dfs(r + 1, c, mask, curr, res);
        dfs(r - 1, c, mask, curr, res);
        dfs(r, c + 1, mask, curr, res);
        dfs(r, c - 1, mask, curr, res);
    }
}

// simple logic
/**
class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> result = new ArrayList<>();
        if (heights == null || heights.length == 0) return result;

        int m = heights.length;
        int n = heights[0].length;
        // int[][] count = new int[m][n];

        // 1. BFS for Pacific (top row = 0, left col = 0)
        Queue<int[]> pacificQueue = new LinkedList<>();
        boolean[][] visitedPacific = new boolean[m][n];

        for (int r = 0; r < m; r++) {
            pacificQueue.offer(new int[]{r, 0});
            visitedPacific[r][0] = true;
        }
        for (int c = 0; c < n; c++) {
            if (!visitedPacific[0][c]) {
                pacificQueue.offer(new int[]{0, c});
                visitedPacific[0][c] = true;
            }
        }
        runBFS(heights, pacificQueue, visitedPacific );

        // 2. BFS for Atlantic (bottom row = m - 1, right col = n - 1)
        Queue<int[]> atlanticQueue = new LinkedList<>();
        boolean[][] visitedAtlantic = new boolean[m][n];

        for (int r = 0; r < m; r++) {
            atlanticQueue.offer(new int[]{r, n - 1});
            visitedAtlantic[r][n - 1] = true;
        }
        for (int c = 0; c < n; c++) {
            if (!visitedAtlantic[m - 1][c]) {
                atlanticQueue.offer(new int[]{m - 1, c});
                visitedAtlantic[m - 1][c] = true;
            }
        }
        runBFS(heights, atlanticQueue, visitedAtlantic);

        // 3. Any cell reached by both oceans will have count == 2
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                // if (count[r][c] == 2) {
                if(visitedPacific[r][c] && visitedAtlantic[r][c] ){
                    result.add(Arrays.asList(r, c));
                }
            }
        }

        return result;
    }

    private void runBFS(int[][] heights, Queue<int[]> queue, boolean[][] visited ) {
        int m = heights.length;
        int n = heights[0].length;
        int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int r = curr[0];
            int c = curr[1];
            // count[r][c]++; // Increment for this ocean

            for (int[] dir : dirs) {
                int nr = r + dir[0];
                int nc = c + dir[1];

                // Must be in-bounds, not yet visited in this BFS, and uphill (>=)
                if (nr >= 0 && nr < m && nc >= 0 && nc < n 
                        && !visited[nr][nc] 
                        && heights[nr][nc] >= heights[r][c]) {
                    visited[nr][nc] = true;
                    queue.offer(new int[]{nr, nc});
                }
            }
        }
    }
}
 */

