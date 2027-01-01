class Solution {
    boolean check(int []arr, int m){
        long carry = 0;
        for(int i=arr.length-1; i>=0; i--){
            carry = Math.max(0,carry+arr[i]-m);
        }
        return carry<=0;
    }
    public int minimizeArrayValue(int[] nums) {
        int l = 0, h = 0;
        for(int e: nums) h = Math.max(h,e);

        int ps = -1;
        while(l<=h){
            int m = (h-l)/2+l;
            if(check(nums,m)){
                ps = m;
                h = m-1;
            }
            else l = m+1;
        }
        return ps;
    }
}