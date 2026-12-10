class Solution {
    public int maxCount(int[] banned, int n, int maxSum) {
        Arrays.sort(banned);
        int j=0, l = banned.length;
        int ans = 0, sum = 0;

        for(int i=1; i<=n; i++){
            
            while(j<l && banned[j] < i) j++;

            if(j!=l && banned[j] == i) continue;

            sum += i;
            if(sum > maxSum) return ans;

            ans++;
        }
        return ans;
    }
}