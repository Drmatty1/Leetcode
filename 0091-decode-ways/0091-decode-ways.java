class Solution {
    char []c;
    int l;
    int sol(int i){
        if(i>=l) return 1;
        
        int ans = sol(i+1);
        
        if( i+1 < l && c[i] <= '2' && c[i+1] <= '6') 
            ans += sol(i+2);
        
        return ans;
    }
    int sol2(){
        int []dp = new int[l+2];
        dp[l] = dp[l+1] = 1;

        for(int i=l-1; i>=0; i--){

            if(c[i] == '0') continue;

            int ans = dp[i+1];
        
            if( i+1 < l && (c[i] == '1' || (c[i] == '2' && c[i + 1] <= '6'))) 
                ans += dp[i+2];
            
            dp[i] = ans;
        }
        return dp[0];
    }
    public int numDecodings(String s) {
        if(s.charAt(0) == '0') return 0;
        c = s.toCharArray();
        l = s.length();
        
        // return sol(0);

        return sol2();
    }
}