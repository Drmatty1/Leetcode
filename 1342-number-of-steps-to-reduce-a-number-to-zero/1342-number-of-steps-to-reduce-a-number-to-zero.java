class Solution {
    static int []dp;
    int sol(int num) {
        if(num== 0)  return 0;
        if(dp[num] != 0) return dp[num];

        if(num%2 == 0) return dp[num] = 1+sol(num/2);
        return dp[num] = 1+sol(num-1);
    }
    public int numberOfSteps(int num) {
        dp = new int[num+1];
        return sol(num);
    }
}