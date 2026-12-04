class Solution {
    boolean check(int[]a, int mid, long k){
        if(mid==0) return true;
        for(int e : a){
            k -= e/mid;
            if(k<=0) return true;
        }
        return false;
    }
    public int maximumCandies(int[] candies, long k) {

        int l=0, h = 1;
        for(int e: candies) h = Math.max(h,e);
        int ps = 0;

        while(l<=h){
            int mid = (h-l)/2+l;
            if(check(candies,mid,k)){
                ps = mid;
                l = mid+1;
            }
            else h = mid-1;
        }
        return ps;
    }
}