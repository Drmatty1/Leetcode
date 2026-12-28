class Solution {
    public int[] countBits(int n) {
        
        int []res = new int[n+1];

        for(int i=0; i<=n; i++){
            int e = i;
            while (e != 0) {
                res[i] += (e & 1);
                e >>>= 1;
            }
        }
        return res;
    }
}