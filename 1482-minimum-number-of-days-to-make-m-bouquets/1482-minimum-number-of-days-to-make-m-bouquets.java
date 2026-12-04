class Solution {
    boolean check(int []a, int mid, int m, int k){
        int count  = 0;
        for(int e: a){
            if(e<=mid){
                count++;
                if(count == k){
                    m--;
                    count = 0;
                    if(m == 0) return true;
                }
            }
            else count = 0;
        }
        return false;
    }
    public int minDays(int[] bloomDay, int m, int k) {
        if(m*k > bloomDay.length) return -1;
        
        int l = 1, h = 1;
        for(int e: bloomDay) if(e>h) h = e;

        int ps = -1;

        while(l<=h){
            int mid = (l+h)/2;
            
            if(check(bloomDay,mid,m,k)){
                ps = mid;
                h = mid-1;
            }
            else l = mid+1;
        }

        return ps;
    }
}