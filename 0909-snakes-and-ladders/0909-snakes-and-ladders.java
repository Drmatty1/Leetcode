class Solution {

    public int snakesAndLadders(int[][] board) {

        int n = board.length;
        int target = n * n;

        Queue<Integer> q = new LinkedList<>();

        boolean[] vis = new boolean[target + 1];

        q.add(1);
        vis[1] = true;

        int moves = 0;

        while (!q.isEmpty()) {

            int size = q.size();

            for (int i = 0; i < size; i++) {

                int curr = q.poll();

                if (curr == target) return moves;

                // Try dice values 1 to 6
                for (int d = 1; d <= 6; d++) {

                    int next = curr + d;

                    if (next > target) break;

                    // Convert square number to coordinates
                    int row = n - 1 - (next - 1) / n;
                    int col = (next - 1) % n;

                    if (((next - 1) / n) % 2 == 1) {
                        col = n - 1 - col;
                    }

                    // Apply snake or ladder
                    if (board[row][col] != -1) {
                        next = board[row][col];
                    }

                    if (!vis[next]) {

                        vis[next] = true;
                        q.add(next);
                    }
                }
            }

            moves++;
        }

        return -1;
    }
}