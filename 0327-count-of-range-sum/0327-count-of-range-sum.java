class Solution {
    int sol_BIT(int[] nums, int lower, int upper) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        long[] sorted = prefix.clone();
        Arrays.sort(sorted);

        // Deduplicate in-place
        int m = 0;
        for (int i = 0; i <= n; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) {
                sorted[m++] = sorted[i];
            }
        }

        int[] bit = new int[m + 1];
        int count = 0;

        for (long p : prefix) {
            int rightIdx = upperBound(sorted, m, p - lower); // count of values <= p - lower
            int leftIdx = lowerBound(sorted, m, p - upper);  // count of values <  p - upper
            count += query(bit, rightIdx) - query(bit, leftIdx);

            int rank = lowerBound(sorted, m, p) + 1;
            update(bit, m, rank, 1);
        }

        return count;
    }
    // First index with sorted[idx] >= target
    private int lowerBound(long[] arr, int len, long target) {
        int lo = 0, hi = len;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (arr[mid] < target) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }

    // First index with sorted[idx] > target
    private int upperBound(long[] arr, int len, long target) {
        int lo = 0, hi = len;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (arr[mid] <= target) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }

    private void update(int[] bit, int maxIdx, int idx, int delta) {
        while (idx <= maxIdx) {
            bit[idx] += delta;
            idx += idx & -idx;
        }
    }

    private int query(int[] bit, int idx) {
        int sum = 0;
        while (idx > 0) {
            sum += bit[idx];
            idx -= idx & -idx;
        }
        return sum;
    }


    public int countRangeSum(int[] nums, int lower, int upper) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        long[] temp = new long[n + 1];
        return mergeSort(prefix, temp, 0, n, lower, upper);
    }

    private int mergeSort(long[] prefix, long[] temp, int left, int right, int lower, int upper) {
        if (left >= right) return 0;

        int mid = left + (right - left) / 2;
        int count = mergeSort(prefix, temp, left, mid, lower, upper)
                  + mergeSort(prefix, temp, mid + 1, right, lower, upper);

        // 1. Two-pointer counting pass across sorted halves
        int lo = mid + 1;
        int hi = mid + 1;
        for (int i = left; i <= mid; i++) {
            while (lo <= right && prefix[lo] - prefix[i] < lower) lo++;
            while (hi <= right && prefix[hi] - prefix[i] <= upper) hi++;
            count += (hi - lo);
        }

        // 2. Standard ascending merge
        merge(prefix, temp, left, mid, right);
        return count;
    }

    private void merge(long[] prefix, long[] temp, int left, int mid, int right) {
        int i = left, j = mid + 1, k = left;

        while (i <= mid && j <= right) {
            if (prefix[i] <= prefix[j]) {
                temp[k++] = prefix[i++];
            } else {
                temp[k++] = prefix[j++];
            }
        }
        while (i <= mid) temp[k++] = prefix[i++];
        while (j <= right) temp[k++] = prefix[j++];

        System.arraycopy(temp, left, prefix, left, right - left + 1);
    }
}
