class Solution {
    List<List<Integer>> ans;
    void solve( int i, int n, int k, List<Integer>t ){
        if( k == 0 ){
            ans.add(new ArrayList(t));
            return;
        }
        if(i > n) return ;

        for(int j=i; j<=n; j++){
            t.add(j);
            solve(j+1, n, k-1, t);
            t.remove(t.size()-1);
        }

    }
    public List<List<Integer>> combine(int n, int k) {
        ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        solve( 1, n, k, temp );
        return ans;
    }
}