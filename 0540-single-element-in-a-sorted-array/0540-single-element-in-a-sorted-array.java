class Solution {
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