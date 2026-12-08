
class Solution {

    boolean sol(int[] nums, boolean[] used,
                int k, int start, int currSum, int target) {

        // Only one subset remains; it must be valid
        if (k == 1) return true;

        // Current subset completed.
        // Now recursively build the remaining subsets.
        if (currSum == target) {
            return sol(nums, used, k - 1, 0, 0, target);
        }

        for (int i = start; i < nums.length; i++) {

            if (used[i]) continue;

            if (currSum + nums[i] > target) continue;

            // Skip equivalent choices
            if (i > start && nums[i] == nums[i - 1]
                    && !used[i - 1]) continue;

            // Pick
            used[i] = true;

            if (sol(nums, used, k, i + 1,
                    currSum + nums[i], target)) {
                return true;
            }

            // Backtrack
            used[i] = false;
        }

        return false;
    }

    public boolean canPartitionKSubsets(int[] nums, int k) {

        int sum = 0;
        for (int x : nums) sum += x;

        if (sum % k != 0 || nums.length < k)
            return false;

        int target = sum / k;

        // nums = nums.clone();
        Arrays.sort(nums);

        // Descending order
        for (int l = 0, r = nums.length - 1; l < r; l++, r--) {
            int temp = nums[l];
            nums[l] = nums[r];
            nums[r] = temp;
        }

        if (nums[0] > target) return false;

        boolean[] used = new boolean[nums.length];

        return sol(nums, used, k, 0, 0, target);
    }
}
