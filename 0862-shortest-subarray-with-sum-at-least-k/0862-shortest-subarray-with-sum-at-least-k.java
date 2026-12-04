class Solution {
    public int shortestSubarray(int[] nums, int k) {
        int n = nums.length;
        // Use long: 10^5 elements * 10^5 value = 10^10, which overflows 32-bit int
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        int ans = n + 1;
        Deque<Integer> dq = new ArrayDeque<>();

        for (int j = 0; j <= n; j++) {
            // Rule 1: Shrink from front while window sum >= k
            while (!dq.isEmpty() && prefix[j] - prefix[dq.peekFirst()] >= k) {
                ans = Math.min(ans, j - dq.pollFirst());
            }

            // Rule 2: Maintain strictly increasing prefix sums in the deque
            while (!dq.isEmpty() && prefix[j] <= prefix[dq.peekLast()]) {
                dq.pollLast();
            }

            dq.offerLast(j);
        }

        return ans <= n ? ans : -1;
    }
}