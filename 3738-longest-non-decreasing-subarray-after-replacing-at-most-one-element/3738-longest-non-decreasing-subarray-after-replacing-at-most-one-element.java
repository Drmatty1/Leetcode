class Solution {

    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int []l = new int[n];
        int []r = new int[n];
        Arrays.fill(l,1);
        Arrays.fill(r,1);
        for(int i=1; i<n; i++){
            if(nums[i]>=nums[i-1]) l[i] = 1+l[i-1];
            if(nums[n-i-1]<=nums[n-i]) r[n-i-1] = 1+r[n-i];
        }

        int ans = 1;
        for(int i=0; i<n; i++){
            int a = (i>0?l[i-1]:0);
            int b = (i<n-1?r[i+1]:0);

            ans = Math.max(ans,1+Math.max(a,b));

            if(i>0 && i<n-1 && nums[i-1] <= nums[i+1])
                ans = Math.max(ans,a+b+1);
        }

        return ans;
    }
}
