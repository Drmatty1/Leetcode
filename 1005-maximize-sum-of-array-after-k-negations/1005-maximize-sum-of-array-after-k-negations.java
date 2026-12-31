class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        int n = nums.length;

        int sum=0;
        int abs = 100;

        for(int e: nums){ 
            sum+=e;
            if(Math.abs(e) < abs){
                abs = Math.abs(e);
            }
        }

        Arrays.sort(nums);
        for(int e: nums) {
            if(e>0 || k==0 ){
                break;
            }
            else sum -= 2*e;
            k--;
        }

        if(k%2==1) sum -= 2*abs;
        return sum;
    }
}