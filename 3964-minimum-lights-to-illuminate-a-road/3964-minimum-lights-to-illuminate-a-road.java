class Solution {
    public int minLights(int[] lights) {
        int ans = 0;
        int n = lights.length;

        int []leftRange = new int[n+1];
        leftRange[n] = n;
        for(int i=n-1; i>=0; i--) {
            int v = lights[i];
            int lb = Math.max(0, i - v);
            leftRange[i] = Math.min(lb, leftRange[i+1]);
        }

        int []rightRange = new int[n];
        rightRange[0] = lights[0];
        for(int i=1; i<n; i++) {
            int v = lights[i];
            int ub = Math.min(n - 1, i + v);
            rightRange[i] = Math.max(ub, rightRange[i-1]);
        }
        
        int count = 0;
        for(int i=0; i<n; i++){
            int fromRight = leftRange[i+1];
            int fromLeft = (i>0?rightRange[i-1]:(-1));
            int fromCurr = lights[i];
            
            if( !(fromRight <= i || fromLeft >= i || fromCurr > 0) ) count++;  
            else{
                // System.out.println(i+" "+count);
                ans += count/3 + (count%3==0?0:1);
                count = 0;
            }
        }

        // for(int e: leftRange) System.out.print(e+" ");
        // System.out.println();
        // for(int e: rightRange) System.out.print(e+" ");
        // System.out.println();

        ans += count/3 + (count%3==0?0:1);
        return ans;
    }
}