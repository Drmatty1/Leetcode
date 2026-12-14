class Solution {
    class DSU{
        int []par;
        int components;
        DSU(int n){
            par = new int[n];
            for(int i=0; i<n; i++) par[i] = i;
            components = n;
        }
        int find(int i){ 
            if(i == par[i]) return i;
            return par[i] = find(par[i]);
        }
        void union(int a, int b){
            int pa = find(a), pb = find(b);
            if(pa != pb){
                par[pb] = pa;
                components--;
            }
        }
    }
    public int makeConnected(int n, int[][] connections) {
        int E = connections.length;
        if( E < n-1 ) return -1;

        DSU dsu = new DSU(n);
        for(int []e: connections){
            dsu.union(e[0],e[1]);
        }

        // int count = 0;
        // for(int i=0; i<n; i++) if(dsu.par[i] == i) count++;

        return dsu.components-1;
    }
}