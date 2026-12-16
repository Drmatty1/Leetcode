class Solution {
  
    int solOP(int[] nums) {
        int n = nums.length;

        // dp0[i] = Longest non-decreasing subarray ending at i, no replacement.
        // dp0[i] = nums[i] >= nums[i-1] ? dp0[i-1] + 1 : 1

        // dp1[i] = Longest subarray ending at i, using at most one
        // replacement before i.
        // dp1[i] = max(2, dp1[i-1]+1, dp0[i-2]+2)
        // Conditions: nums[i]>=nums[i-1], nums[i]>=nums[i-2] respectively.

        int prev2Dp0 = 0; // dp0[i - 2]
        int prevDp0 = 1;  // dp0[i - 1]
        int prevDp1 = 1;  // dp1[i - 1]
        int ans = 1;

        for (int i = 1; i < n; i++) {
            // dp0[i]
            int currDp0 = (nums[i] >= nums[i - 1]) ? prevDp0 + 1 : 1;

            // dp1[i]
            int currDp1 = 2; // Replace nums[i-1]

            if (nums[i] >= nums[i - 1]) {
                currDp1 = Math.max(currDp1, prevDp1 + 1); // Extend dp1[i-1]
            }
            if (i >= 2 && nums[i] >= nums[i - 2]) {
                currDp1 = Math.max(currDp1, prev2Dp0 + 2); // Replace nums[i-1]
            }

            // Replace nums[i] and extend dp0[i-1]
            int replaceHere = prevDp0 + 1;

            ans = Math.max(ans, Math.max(currDp1, replaceHere));

            // Roll DP states
            prev2Dp0 = prevDp0;
            prevDp0 = currDp0;
            prevDp1 = currDp1;
        }

        return ans;
    }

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
