class Solution {
    static final int []dp = new int[1000001];
    int sol(int num) {
        if(num== 0)  return 0;
        if(dp[num] != 0) return dp[num];

        if(num%2 == 0) return dp[num] = 1+sol(num/2);
        return dp[num] = 1+sol(num-1);
    }
    public int numberOfSteps(int num) {
        return sol(num);
    }
}