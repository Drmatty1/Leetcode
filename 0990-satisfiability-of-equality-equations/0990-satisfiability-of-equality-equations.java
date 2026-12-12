class Solution {
    class DSU{
        int []par ;
        DSU(){
            par = new int[128];
            for(int i=0; i<128; i++ ) par[i] = i;
        }
        int find(int i){
            if(par[i] == i) return i;
            return par[i] = find(par[i]);
        }
        void union(int a, int b){
            int pa = find(a), pb = find(b);
            if(pa != pb){
                par[pa] = pb;
            }
        }
    }
    public boolean equationsPossible(String[] equations) {
        DSU dsu = new DSU();
        for(String s: equations){
            if(s.charAt(1) == '=') 
                dsu.union(s.charAt(0),s.charAt(3));
        }
        for(String s: equations){
            if(s.charAt(1) != '=') 
                if(dsu.find(s.charAt(0)) ==dsu.find(s.charAt(3)) )
                    return false;
        }
        return true;
    }
}