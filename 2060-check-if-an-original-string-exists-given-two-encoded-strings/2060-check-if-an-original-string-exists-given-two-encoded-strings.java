class Solution {
    private Boolean[][][] memo;
    private String s1, s2;
    private int n1, n2;
    private static final int OFFSET = 1000;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n1 = s1.length();
        this.n2 = s2.length();
        // diff stays within [-999, 999], shifted by OFFSET to [1, 1999]
        this.memo = new Boolean[n1 + 1][n2 + 1][2001];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n1 && j == n2) {
            return diff == 0;
        }
        if (memo[i][j][diff + OFFSET] != null) {
            return memo[i][j][diff + OFFSET];
        }

        boolean res = false;

        // 1. If s1[i] is a digit, try all 1 to 3 digit prefixes
        if (i < n1 && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < Math.min(i + 3, n1); k++) {
                if (!Character.isDigit(s1.charAt(k))) break;
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + num)) {
                    res = true;
                    break;
                }
            }
        }
        // 2. If s2[j] is a digit, try all 1 to 3 digit prefixes
        else if (j < n2 && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < Math.min(j + 3, n2); k++) {
                if (!Character.isDigit(s2.charAt(k))) break;
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - num)) {
                    res = true;
                    break;
                }
            }
        }
        // 3. Neither current character is a digit
        else if (diff == 0) {
            if (i < n1 && j < n2 && s1.charAt(i) == s2.charAt(j)) {
                res = dfs(i + 1, j + 1, 0);
            }
        } else if (diff > 0) {
            // s1 is ahead; s2's letter gets absorbed by s1's wildcards
            if (j < n2) {
                res = dfs(i, j + 1, diff - 1);
            }
        } else {
            // s2 is ahead; s1's letter gets absorbed by s2's wildcards
            if (i < n1) {
                res = dfs(i + 1, j, diff + 1);
            }
        }

        return memo[i][j][diff + OFFSET] = res;
    }
}
