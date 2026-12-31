class Solution {

    int[] bit;
    int n;

    void update(int i, int val) {
        while (i <= n) {
            bit[i] += val;
            i += i & -i;
        }
    }

    int query(int i) {
        int sum = 0;

        while (i > 0) {
            sum += bit[i];
            i -= i & -i;
        }

        return sum;
    }

    public int[][] reconstructQueue(int[][] people) {

        n = people.length;
        bit = new int[n + 1];

        // Initially, all positions are empty.
        for (int i = 1; i <= n; i++) {
            bit[i] = i & -i;
        }

        // Shortest first, and larger k first for equal heights.
        Arrays.sort(people, (a, b) -> {
            if (a[0] != b[0])
                return Integer.compare(a[0], b[0]);

            return Integer.compare(b[1], a[1]);
        });

        int[][] ans = new int[n][2];

        for (int[] p : people) {

            int k = p[1];

            // Find the (k+1)th empty position.
            int l = 0, r = n-1;
            int ps = -1;

            while (l <= r) {
                int mid = l + (r - l) / 2;

                if (query(mid+1) >= k+1 ) {
                    r = mid-1;
                    ps = mid;
                } else {
                    l = mid + 1;
                }
            }

            // Place person at the found position.
            ans[ps] = p;

            // Mark this position as occupied.
            update(ps+1, -1);
        }

        return ans;
    }
}