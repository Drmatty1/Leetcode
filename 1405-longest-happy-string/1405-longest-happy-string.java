class Solution {
    public String longestDiverseString(int a, int b, int c) {
        
        int[] f = new int[]{a,b,c};
        PriorityQueue<Integer> pq = new PriorityQueue<>((x,y)->f[y]-f[x]);
        pq.add(0);
        pq.add(1);
        pq.add(2);
        StringBuilder sb = new StringBuilder();

        int len = a+b+c;
        int prev = -1;

        while(sb.length() < len && pq.size()>0){

            int curr = pq.poll();
            if(f[curr]==0) continue;

            int maxFreq = Math.max(f[0],Math.max(f[1],f[2]));
            int maxAllowed = (f[curr]==maxFreq?2:1);

            int min = Math.min(maxAllowed,f[curr]);
            f[curr] -= min;
            while(min-->0) sb.append((char)(curr+'a'));

            if(prev != -1) pq.add(prev);

            // if(f[curr]>0) prev = curr;
            // else prev = -1;
            prev = (f[curr]>0?curr:(-1));
        }

        // System.out.println(sb);

        if(sb.length()<=a+b+c) return new String(sb);
        return "";
    }
}














