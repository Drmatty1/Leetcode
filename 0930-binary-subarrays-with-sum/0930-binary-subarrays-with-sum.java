class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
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
}