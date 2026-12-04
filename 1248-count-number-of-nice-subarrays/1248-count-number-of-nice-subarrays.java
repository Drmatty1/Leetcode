class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        int n = nums.length;
        map.put(0,1);
        int psum = 0;
        int ans= 0 ;
        for(int i=0; i<n; i++){
            psum += (nums[i]%2==1)?1:0;
            ans += map.getOrDefault(psum-k,0);
            map.put(psum, map.getOrDefault(psum,0)+1);
        }
        return ans;
    }
}