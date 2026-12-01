class Solution {

    public int minimumDeleteSum(String s1, String s2) {
        int l1 = s1.length() ;
        int l2 = s2.length();

        int [][]dp = new int[l1+1][l2+1];
        for(int i=1; i<=l1; i++){
            for(int j=1; j<=l2; j++){
                if(s1.charAt(i-1) == s2.charAt(j-1)){
                    dp[i][j] = dp[i-1][j-1]+s1.charAt(i-1);
                }
                else{
                    dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }

        int total = 0;
        for (char c : s1.toCharArray()) total += c;
        for (char c : s2.toCharArray()) total += c;

        return total-2*dp[l1][l2];
    }
}