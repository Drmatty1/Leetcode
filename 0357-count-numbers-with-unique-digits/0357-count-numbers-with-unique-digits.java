class Solution {
    Integer[][][] memo;
    
    // mathematical soln
    int heck(int n) {
        int []a = new int[9];
        a[0] = 1;
        a[1] = 9;
        for(int i=2; i<9; i++){
            a[i] = (10-i+1)*a[i-1];
            // System.out.println(a[i]);
        }
        
        int ans = 0;
        for(int i=0; i<=n; i++){
            ans += a[i];
        }
        return ans;
    }

    // digit dp soln
    int sol(int isStarted, int mask, int i, int n) {
        if (i == n) return 1;
        if (memo[isStarted][mask][i] != null) {
            return memo[isStarted][mask][i];
        }

        int ans = 0;
        for (int d = 0; d <= 9; d++) {
            if ((mask & (1 << d)) != 0) continue;

            int newStart = (isStarted == 1 || d > 0) ? 1 : 0;
            int newMask = (newStart == 1) ? (mask | (1 << d)) : mask;

            ans += sol(newStart, newMask, i + 1, n);
        }

        return memo[isStarted][mask][i] = ans;
    }

    public int countNumbersWithUniqueDigits(int n) {
        memo = new Integer[2][1024][n + 1];
        return sol(0, 0, 0, n);
    }
}