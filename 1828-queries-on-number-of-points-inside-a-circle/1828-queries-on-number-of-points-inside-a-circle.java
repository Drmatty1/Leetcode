class Solution {
    boolean inCircle(int []p, int []c){
        return (c[0]-p[0])*(c[0]-p[0]) + (c[1]-p[1])*(c[1]-p[1]) <= c[2]*c[2];
    }
    int bs_lower(int [][]a, int t){
        int l = 0, h = a.length-1;
        while(l<h){
            int mid = (l+h)/2;
            if( a[mid][0] >=  t){
                h = mid;
            }
            else l = mid+1;
        }
        return l;
    }
    int bs_high(int [][]a, int t){
        int l = 0, h = a.length-1;
        // int ps = -1;
        while(l<=h){
            int mid = (l+h)/2;
            if( a[mid][0] <=  t){
                // ps = mid;
                l = mid+1;
            }
            else h = mid-1;
        }
        return h;
    }

    
    public int[] countPoints(int[][] points, int[][] queries) {
        int n = queries.length;
        Arrays.sort(points, (a,b)->a[0]-b[0]);

        int []ans = new int[n];

        for(int i=0; i<n; i++){
            int []q = queries[i];
            int lx = bs_lower(points, q[0]-q[2]);
            // int ly = bs_high(points, q[0]+q[2]);

            for(int j=lx; j<points.length && points[j][0]<=q[0]+q[2]; j++){
                if(inCircle(points[j],q)) ans[i]++;
            }
        }

        return ans;
    }
}