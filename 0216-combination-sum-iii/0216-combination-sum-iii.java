class Solution {
    List<List<Integer>> ans;
    void solve( int i, int n, int k, int sum, List<Integer>t ){
        if( k == 0 ){
            if(sum == 0) ans.add(new ArrayList(t));
            return;
        }
        if(i > n) return ;

        for(int j=i; j<=n; j++){
            t.add(j);
            solve(j+1, n, k-1, sum-j, t);
            t.remove(t.size()-1);
        }

    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        solve( 1, 9, k, n, temp );
        return ans;
    }
}