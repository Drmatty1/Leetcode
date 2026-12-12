class Solution {

    class DSU {
        int[] par;

        DSU(int n) {
            par = new int[n];
            for (int i = 0; i < n; i++) par[i] = i;
        }

        int find(int i) {
            if (i == par[i]) return i;
            return par[i] = find(par[i]);
        }

        void union(int a, int b) {
            int pa = find(a), pb = find(b);
            if (pa != pb) {
                int priority = (int)(Math.random()*100);
                if(priority < 50) par[pb] = pa;
                else par[pa] = pb;
            }
        }
    }
    boolean common(int [][]a, int i, int j){
        int x1 = a[i][0], y1 = a[i][1];
        int x2 = a[j][0], y2 = a[j][1];
        if(x1 == x2 || y1 == y2) return true;
        return false;
    }
    public int removeStones(int[][] stones) {
        int n = stones.length;
        DSU dsu = new DSU(n);
        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){
                if(common(stones,i,j)) dsu.union(i,j);
            }
        }

        int ans = 0;
        for(int i=0; i<n; i++) if(dsu.par[i] == i) ans++;

        return n-ans;
    }
}