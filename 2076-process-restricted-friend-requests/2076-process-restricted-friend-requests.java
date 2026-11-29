class Solution {
    int[][] restrict;
    class DSU{
        int []par ;
        int n;
        DSU(int size){
            this.n = size;
            par = new int[n];
            for(int i=0; i<n; i++) par[i] = i;
        }

        int find(int i){
            if(par[i] == i) return i;
            return par[i] = find(par[i]);
        }
        boolean union(int a, int b){
            int pa = find(a), pb = find(b);
            if(pa == pb) return true;

            for(int []r: restrict){
                int px = find(r[0]), py = find(r[1]);
                if( (px==pa && py==pb) || (px==pb && py==pa) ){
                    return false;
                }
            }

            par[pb] = pa;
            return true;
        }
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        restrict = restrictions;
        DSU dsu = new DSU(n);
        boolean []res = new boolean[requests.length];
        int i=0;
        for(int []req: requests){
            res[i++] = dsu.union(req[0],req[1]);
        }
        return res;
    }
}