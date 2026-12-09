class Solution {
    boolean []arr;
    int n;
    int sol(int i){
        if(i>n) return 1;

        int ans = 0;
        for(int d=1; d<=n; d++){
            if(arr[d] == false && (d%i==0 || i%d==0)){
                arr[d] = true;
                ans += sol(i+1);
                arr[d] = false;
            }
        }
        return ans;
    }
    public int countArrangement(int n) {
        arr = new boolean[n+1];
        this.n = n;
        return sol(1);
    }
}