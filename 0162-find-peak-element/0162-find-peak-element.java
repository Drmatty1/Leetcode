class Solution {
    public int findPeakElement(int[] nums) {
        int n = nums.length;
        if(n==1) return 0;

        int i=0, j=n-1;
        int ps = j+1;
        int []a = nums;

        while(i<=j){
            int m = (i+j)/2;
            if ( m+1==n || a[m] > a[m+1] ){
                ps = m;
                j = m-1;
            }
            else i = m+1;
        }
        return ps;
    }
}