class Solution {

    boolean sol1(int[][] trips, int capacity) {
        
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[2]-b[2]);
        Arrays.sort(trips,(a,b)->a[1]-b[1]);

        int curr = 0;
        for(int i=0; i<trips.length; i++){
            int []t = trips[i];
            int pos = t[1];
            while(!pq.isEmpty() && pq.peek()[2] <= pos){
                curr-=pq.poll()[0];
            }

            curr += t[0];
            if(curr>capacity) return false;
            pq.add(t);
        }

        return true;
    }

    boolean sol2(int[][] trips, int capacity) {
        
        int []lineSweep = new int[1001];
        for(int []t: trips){
            lineSweep[t[1]] += t[0];
            lineSweep[t[2]] -= t[0];
        }

        int curr = 0;
        for(int e: lineSweep){
            curr += e;
            if(curr>capacity) return false;
        }
        return true;
    }

    public boolean carPooling(int[][] trips, int capacity) {
        
        // return sol1(trips,capacity);

        return sol2(trips,capacity);
    }
}