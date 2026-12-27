class Solution {
    boolean check(int[]a, long m, int trips){
       
        long sum = 0;
        for(int e: a){
            sum += m/e;
        }
        return sum>=trips;
    }
    public long minimumTime(int[] time, int totalTrips) {

        long l=0, h = (long)1e12;
        long ps = 0;

        while(l<=h){
            long mid = (h-l)/2+l;
            if(check(time,mid,totalTrips)){
                ps = mid;
                h = mid-1;
            }
            else l = mid+1;
        }
        return ps;
    }
}