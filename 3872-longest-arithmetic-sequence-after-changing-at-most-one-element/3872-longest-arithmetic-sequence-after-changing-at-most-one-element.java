class Solution {
    
    public int longestArithmetic(int[] nums) {
        
        int n  = nums.length;
        int []a = nums;

        int []L = new int[n];
        L[0] = 1;
        L[1] = 2;
        for(int i=2; i<n; i++){
            if(a[i]-a[i-1] == a[i-1] - a[i-2]) L[i] = L[i-1]+1;
            else L[i] = 2;
        }

        int []R = new int[n];
        R[n-1] = 1;
        R[n-2] = 2;
        for(int i=n-3; i>=0; i--){
            if(a[i+1] - a[i] == a[i+2]-a[i+1]) R[i] = R[i+1]+1;
            else R[i] = 2;
        }

        int ans = 3;
        for(int i = 0; i<n; i++){
            if(i>0) ans = Math.max(ans,1+L[i-1]);
            if(i<n-1) ans = Math.max(ans,1+R[i+1]);

            if(i>0 && i<n-1 && (a[i+1]-a[i-1])%2==0 ){
                int diff = (a[i+1]-a[i-1])/2;
                int l = (i>1 && a[i-1]-a[i-2] == diff )?L[i-1]:1;
                int r = (i<n-2 && a[i+2]-a[i+1] == diff)?R[i+1]:1;

                ans = Math.max(ans,l+1+r);
            }

        }

        return ans;
    }
}