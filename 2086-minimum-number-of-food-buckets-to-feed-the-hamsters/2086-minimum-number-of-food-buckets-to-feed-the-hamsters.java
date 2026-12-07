class Solution {
    public int minimumBuckets(String hamsters) {

        char []c = hamsters.toCharArray();
        int lastIdx = -1;
        int n = c.length;
        int ans = 0;

        for(int i=0; i<n; i++){
            if(c[i] == '.') continue;

            if( i>0 &&  lastIdx == i-1 ) continue;

            if(i<n-1 && (c[i+1] == '.') ){
                lastIdx = i+1;
                ans ++ ;
                continue;
            }

            if(i>0 && c[i-1] == '.'){
                lastIdx = i-1;
                ans ++;
                continue;
            }

            return -1;
        }

        return ans;
    }
}