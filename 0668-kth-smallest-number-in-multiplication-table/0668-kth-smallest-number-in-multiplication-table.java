class Solution {
    boolean findRank(int r, int c, int t, int k){
        
        int j = c, i = 1;
        int rank = 0;
        while(i<=r && j>=1){
            if(i*j > t) j--;
            else{
                rank += j;
                i++;
            }
            if(rank>=k) return true;
        }
        return false;
    }
    public int findKthNumber(int m, int n, int k) {
        int l = 1, h = m*n;
        int ps = -1;
        while(l<=h){
            int mid = (h-l)/2+l;
            if(findRank(m,n,mid,k)){
                ps = mid;
                h = mid-1;
            }
            else l = mid+1;
        }
        return ps;
    }
}