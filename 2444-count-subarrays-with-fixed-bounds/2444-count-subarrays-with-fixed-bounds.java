class Solution {
    public long countSubarrays(int[] nums, int minK, int maxK) {
        long ans = 0;
        int badIdx = -1, minIdx = -1, maxIdx = -1;

        for (int right = 0; right < nums.length; right++) {
            if (nums[right] < minK || nums[right] > maxK) {
                badIdx = right;
            }
            if (nums[right] == minK) {
                minIdx = right;
            }
            if (nums[right] == maxK) {
                maxIdx = right;
            }

            int validStarts = Math.min(minIdx, maxIdx) - badIdx;
            if (validStarts > 0) {
                ans += validStarts;
            }
        }

        return ans;
    }
}