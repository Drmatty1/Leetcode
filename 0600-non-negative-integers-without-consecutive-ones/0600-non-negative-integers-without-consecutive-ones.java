class Solution {
    Integer [][][][] dp;
    int sol( int i, boolean isStarted, String s, boolean max, boolean lastOne){
        if(i>=s.length()) return 1;

        if(dp[i][isStarted?1:0][max?1:0][lastOne?1:0] != null)
            return dp[i][isStarted?1:0][max?1:0][lastOne?1:0];
        
        int ub = max ? (s.charAt(i)-'0') : 1 ;
        
        int ans = 0;
        for(int d=0; d<=ub; d++){
            if(d==1 && lastOne) continue;

            boolean newStarted = isStarted || (d==1);
            boolean newMax = max && (d == ub);
            boolean currOne = (d==1);

            int temp = sol( i+1, newStarted, s, newMax, currOne);
            ans += temp;
        }

        return dp[i][isStarted?1:0][max?1:0][lastOne?1:0] = ans;
    }
    public int findIntegers(int n) {
        String s = Integer.toBinaryString(n);
        int l = s.length();
        dp = new Integer[l][2][2][2];
        return sol(0,false,s,true, false);
    }
}