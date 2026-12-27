class Solution {
    class DSU {
        int[] par;

        DSU(int n) {
            par = new int[n];
            for (int i = 0; i < n; i++) {
                par[i] = i;
            }
        }

        int find(int x) {
            if (par[x] != x) {
                par[x] = find(par[x]); // Path compression
            }
            return par[x];
        }

        void union(int x, int y) {
            int px = find(x);
            int py = find(y);

            if (px != py) {
                par[px] = py;
            }
        }
    }
    public int carFleet(int target, int[] position, int[] speed) {

        int n = speed.length;
        DSU dsu = new DSU(n);

        int [][]arr = new int[n][3];
        for(int i=0; i<n; i++){
            arr[i] =  new int[]{i,position[i],speed[i]};
        }
        Arrays.sort(arr,(a,b)->a[1]-b[1]);

        double max = 0;
        int idx = -1;
        for(int i=n-1; i>=0; i--){
            double curr = (1D*target-arr[i][1])/arr[i][2];

            if(curr <= max){
                dsu.union(arr[i][0],idx);
            }
            else{
                max = curr;
                idx = arr[i][0];
            }
        }

        int ans= 0;
        for(int i=0; i<n; i++) if(dsu.par[i] == i) ans++;

        return ans;
    }
}