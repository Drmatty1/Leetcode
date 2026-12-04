class Solution {
    public int minSizeSubarray(int[] nums, int target) {
        int s = 0, n = nums.length;
        for(int e: nums) s+=e;

        int q = target/s;
        int r  = target%s;

        // int []a = new int[2*n];
        // for(int i=0; i<2*n; i++) a[i] = nums[i%n];
        int []a = nums;

        int i = 0;
        int res = 3 * n;
        long sum = 0;

        for (int j = 0; j < 2 * n; j++) {
            sum += nums[j % n];

            while (sum > r && i <= j) {
                sum -= nums[i % n];
                i++;
            }

            if (sum == r) {
                res = Math.min(res, j - i + 1);
            }
        }

        if(res == 3*n) return -1;
        return q*n+res;
    }
}