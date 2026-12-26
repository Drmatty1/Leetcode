class Solution {
    int bs(int[]nums, int s, int e, int t){
        while(s<=e){
            int mid = (e-s)/2+s;
            if( nums[mid] > t ){
                e = mid-1;
            }
            else if( nums[mid] < t){
                s = mid+1;
            }
            else return mid;
        }
        return -1;
    }
    public int search(int[] nums, int t) {
        int n = nums.length;
        int i=0, j = nums.length-1;
        while(i<j){
            int mid = (j-i)/2+i;
            if(nums[mid]>=nums[0] ){
                i = mid+1;
            }
            else {
                j = mid;
            }
            
        }

        // System.out.println(j);
        int a = bs(nums,0,j-1,t);
        int b = bs(nums,j,n-1,t);
        // System.out.println(a+" "+b);
        if( a < 0 ){
            if( b < 0) return -1;
            return b;
        }
        else{
            return a;
        }

    }
}