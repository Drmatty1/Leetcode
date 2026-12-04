class Solution {
    int atMost(int[] nums, int k) {
        if (k < 0) return 0;
        int left = 0, oddCount = 0, total = 0;

        for (int right = 0; right < nums.length; right++) {
            oddCount += nums[right] & 1;
            while (oddCount > k) {
                oddCount -= nums[left] & 1;
                left++;
            }
            total += right - left + 1;
        }
        return total;
    }
    int sol_1(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }

    int sol_2(int[] nums, int goal) {
        Map<Integer,Integer> map = new HashMap<>();
        int n = nums.length;
        map.put(0,1);
        int psum = 0;
        int ans= 0 ;
        for(int i=0; i<n; i++){
            psum += nums[i];
            ans += map.getOrDefault(psum-goal,0);
            map.put(psum, map.getOrDefault(psum,0)+1);
        }
        return ans;
    }

    public int numSubarraysWithSum(int[] nums, int goal) {
        return sol_1(nums,goal);
    }
}