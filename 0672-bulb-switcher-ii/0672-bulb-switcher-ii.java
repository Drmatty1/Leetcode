class Solution {
    Set<Integer> set;

    int []buttons = {6,4,2,1};
    // 110(6), 100, 010,001
    boolean [][]dp ;

    void sol(int p, int mask){
        if(p==0){
            set.add(mask);
            return ;
        } 

        if(dp[p][mask]) return;

        for(int b: buttons){
            sol(p-1,mask^b);
        }

        dp[p][mask] = true;
    }

    int sol_OP(int n, int presses) {
        if (presses == 0) return 1;
        n = Math.min(n, 3);
        if (n == 1) return 2;
        if (n == 2) return presses == 1 ? 3 : 4;
        if (presses == 1) return 4;
        return presses == 2 ? 7 : 8;
    }

    public int flipLights(int n, int presses) {
        if(presses==0) return 1;
        if(n==1) return 2;
        if(n==2){
            if(presses==1) return 3;
            return 4;
        }

        dp = new boolean[presses+1][8];
        set = new HashSet<>();
        sol(presses,7);
        return set.size();
    }
}