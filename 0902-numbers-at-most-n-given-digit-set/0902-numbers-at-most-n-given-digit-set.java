class Solution {
    int []dig;
    int l;
    
    Integer [][][]dp;
    
    int sol( int i, boolean isStarted, String s, boolean max){
        if(i>=s.length()) return 1;

        if(dp[i][isStarted?1:0][max?1:0] != null)
            return dp[i][isStarted?1:0][max?1:0];
        
        int ub = max ? (s.charAt(i)-'0') : dig[l] ;
        
        int ans = 0;
        for(int d: dig){

            if(d > ub) continue;
            if( isStarted && d==0 ) continue;

            boolean newMax = max && (d == ub);
            boolean newStarted = isStarted || (d>0);
    
            int temp = sol( i+1, newStarted, s, newMax);
            ans += temp;
        }

        return dp[i][isStarted?1:0][max?1:0] = ans;
    }
    public int atMostNGivenDigitSet(String[] digits, int n) {
        l = digits.length;

        dig = new int[l+1];
        dig[0] = 0;
        for(int i=1; i<=l; i++) dig[i] = Integer.parseInt(digits[i-1]);
    
        String s = String.valueOf(n);

        dp = new Integer[s.length()+1][2][2];
        return sol(0,false, s,true)-1;
    }
}