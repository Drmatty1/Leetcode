class Solution {
    public int maxSumSubmatrix(int[][] matrix, int k) {
        int m = matrix.length;
        int n = matrix[0].length;

        // Guarantee m <= n by transposing so the O(m^2) loop runs on the smaller dimension
        if (m > n) {
            int[][] transposed = new int[n][m];
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    transposed[j][i] = matrix[i][j];
                }
            }
            return maxSumSubmatrix(transposed, k);
        }

        int ans = Integer.MIN_VALUE;
        int[] colSum = new int[n];

        for (int top = 0; top < m; top++) {
            Arrays.fill(colSum, 0);

            for (int bottom = top; bottom < m; bottom++) {
                // 1. Compress rows [top..bottom] into 1D column sums
                for (int col = 0; col < n; col++) {
                    colSum[col] += matrix[bottom][col];
                }

                // 2. Fast path: O(n) Kadane's check
                int kadaneCurr = 0;
                int kadaneMax = Integer.MIN_VALUE;
                for (int x : colSum) {
                    kadaneCurr = Math.max(x, kadaneCurr + x);
                    kadaneMax = Math.max(kadaneMax, kadaneCurr);
                }

                if (kadaneMax <= k) {
                    ans = Math.max(ans, kadaneMax);
                    if (ans == k) return k;
                    continue;
                }

                // 3. Exact 1D max subarray sum <= k via TreeSet
                TreeSet<Integer> prefixSet = new TreeSet<>();
                prefixSet.add(0);
                int prefix = 0;

                for (int x : colSum) {
                    prefix += x;
                    Integer prev = prefixSet.ceiling(prefix - k);
                    if (prev != null) {
                        ans = Math.max(ans, prefix - prev);
                        if (ans == k) return k;
                    }
                    prefixSet.add(prefix);
                }
            }
        }

        return ans;
    }
}