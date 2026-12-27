class Solution {
    boolean check(int[]a, long m, int trips){
       
        long sum = 0;
        for(int e: a){
            sum += m/e;
        }
        return sum>=trips;
    }
    public long minimumTime(int[] time, int totalTrips) {

        long l=0, h = (long)1e14;
        long ps = 0;

        for(int t: time) {
            h = Math.min(h, (long)t*totalTrips);
        }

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