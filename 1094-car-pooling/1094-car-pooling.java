class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        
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
}