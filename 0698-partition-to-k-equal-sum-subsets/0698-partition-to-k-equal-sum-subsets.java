class Solution {
    // Boolean []dp ;
    boolean subSum(int []a, int i, int t){
        if(t==0) return true;
        if(t<0 || i==a.length) return false;

        // if(dp[i])

        //skip
        boolean skip = subSum(a,i+1,t);
        if(skip) return true;

        //pick
        int prev = a[i];
        a[i] = 0;
        boolean pick = subSum(a,i+1,t-prev);
        if(pick == false) a[i] = prev;
        
        return pick;
    }
    boolean sol(int[] nums, int k) {
        int sum = 0;
        for(int e: nums) sum+=e;

        if(sum%k != 0) return false;

        int part = sum/k;
        while(k-->1){
            // dp = new Boolean[nums.length];
            boolean res = subSum(nums,0,part);
            // for(int e: nums) System.out.print(e+" ");
            // System.out.println();
            if(res == false) return false;
        }

        return true;
    }
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int n = nums.length;
        int []a= new int[nums.length];
        for(int i=n-1; i>=0; i--) a[n-i-1] = nums[i];
        return sol(nums,k)||sol(a,k);
    }
}