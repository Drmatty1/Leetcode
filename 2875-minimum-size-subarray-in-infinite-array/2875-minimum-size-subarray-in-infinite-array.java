class Solution {
    public int minSizeSubarray(int[] nums, int target) {
        int s = 0, n = nums.length;
        for(int e: nums) s+=e;

        int q = target/s;
        int r  = target%s;

        // int []a = new int[2*n];
        // for(int i=0; i<2*n; i++) a[i] = nums[i%n];
        int []a = nums;

        int i=0, j=0;
        int res = 3*n;
        int sum = 0;
        target = r;

        while(j<2*n){
            if(sum == target){
                res = Math.min(res,(j-i+n)%n);
                sum -= a[i%n];
                i++;
            }
            else if(sum > target){
                sum -= a[i%n];
                i++;
            }
            else{
                sum += a[j%n];
                j++;
            }

        }

        if(res == 3*n) return -1;
        return q*n+res;
    }
}