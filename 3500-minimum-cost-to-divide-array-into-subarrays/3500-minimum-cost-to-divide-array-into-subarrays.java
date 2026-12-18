class Solution {
    int []a;
    long k;
    int n;
    int[] pre;
    int[] c;

    Long [][]dp;
    long sol(int i, int order){
        if(i==n) return 0;

        if(dp[i][order] != null) return dp[i][order];

        long ans = Long.MAX_VALUE;
        for(int j=i; j<n; j++){
            long curr = (pre[j+1]+k*order)*(c[j+1]-c[i]);
            long next = sol(j+1,order+1);
            // System.out.println(i+" "+j+" "+curr+" "+next);
            ans = Math.min(ans,curr+next);
        }

        return dp[i][order] = ans;
    }

    Long []dp1;
    long sol1(int i) {
        if (i == n) return 0;
        if (dp1[i] != null) return dp1[i];

        long ans = Long.MAX_VALUE;
        for (int j = i; j < n; j++) {
            long base = 1L*pre[j + 1] * (c[j + 1] - c[i]); // no k here
            ans = Math.min(ans, base + sol1(j + 1));
        }

        // Charge +k to every remaining element from i to n-1
        return dp1[i] = ans + k * (c[n] - c[i]);
    }

    public long minimumCost(int[] nums, int[] cost, int k) {
        this.k = k;
        a = nums;
        n = nums.length;
        
        pre = new int[n+1];
        c = new int[n+1];

        for(int i=0; i<n; i++) pre[i+1] = pre[i]+nums[i];
        for(int i=0; i<n; i++) c[i+1] = c[i]+cost[i];

        // dp = new Long[n][n+1];
        // return sol(0,1);

        dp1 = new Long[n];
        return sol1(0);
    }
}