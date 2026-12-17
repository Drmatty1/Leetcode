class Solution {
    public List<Integer> fallingSquares(int[][] positions) {
        
        int n = positions.length;
        int []ans = new int[n];

        for(int i=0; i<n; i++){

            boolean flag = true;

            for(int j=i-1; j>=0; j--){
                int x = positions[i][0], y = positions[i][1]+x;
                int p = positions[j][0], q = positions[j][1]+p;
                if( x >= q || y <= p ) continue;
                ans[i] = Math.max(ans[i],ans[j] + y-x);
                flag = false;
            }
            if(flag)
                ans[i] = positions[i][1];
        }

        // for(int e: ans) System.out.println(e+" ");

        List<Integer> l = new ArrayList<>();
        int max = 0;
        for(int e: ans) {
            max = Math.max(max,e);
            l.add(max);
        }
        return l;
    }
}