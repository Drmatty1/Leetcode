class Solution {
    List<List<String>> ans = new ArrayList<>();

    boolean[] col;
    boolean[] diag1;
    boolean[] diag2;

    char[][] board;
    int n;

    void solve(int row) {

        // All queens placed
        if (row == n) {
            List<String> temp = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                temp.add(new String(board[i]));
            }

            ans.add(temp);
            return;
        }

        // Try every column
        for (int c = 0; c < n; c++) {

            int d1 = row - c + n - 1;
            int d2 = row + c;

            // Check whether position is safe
            if (col[c] || diag1[d1] || diag2[d2])
                continue;

            // Place queen
            board[row][c] = 'Q';
            col[c] = true;
            diag1[d1] = true;
            diag2[d2] = true;

            solve(row + 1);

            // Backtrack
            board[row][c] = '.';
            col[c] = false;
            diag1[d1] = false;
            diag2[d2] = false;
        }
    }

    public List<List<String>> solveNQueens(int n) {
        this.n = n;

        board = new char[n][n];

        for (int i = 0; i < n; i++)
            Arrays.fill(board[i], '.');

        col = new boolean[n];
        diag1 = new boolean[2 * n - 1];
        diag2 = new boolean[2 * n - 1];

        solve(0);

        return ans;
    }
}