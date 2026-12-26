class Solution {
    int singleNonDuplicateOP(int[] nums) {
        int lo = 0, hi = nums.length - 1;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (mid % 2 == 1) mid--;            // always compare pairs starting at an even index
            if (nums[mid] == nums[mid + 1]) lo = mid + 2;
            else hi = mid;
        }
        return nums[lo];
    }
    public int singleNonDuplicate(int[] nums) {
        int n = nums.length;
        if(n==1) return nums[0];

        if(nums[0] != nums[1] ) return nums[0];
        if(nums[n-2] != nums[n-1] ) return nums[n-1];

        int i=2, j = n-3;
        int ps = -1;
        int[]a = nums;

        while(i<=j){
            int m = (i+j)/2;
            
            if(a[m] != a[m-1] && a[m] != a[m+1]) return a[m];

            boolean ans = (a[m]==a[m-1])?((m-1)%2==0):(m%2==0);
        
            if(ans){
                i = m+1;
            }
            else j = m-1;
        }

        return -1;
    }
}