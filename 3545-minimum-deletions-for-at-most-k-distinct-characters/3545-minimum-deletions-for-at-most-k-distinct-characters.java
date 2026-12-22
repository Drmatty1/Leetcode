class Solution {
    public int minDeletion(String s, int k) {
        int []f = new int[26] ;
        char []arr = s.toCharArray();

        for(char c: arr){
            f[c-'a'] ++;
        }

        int count = 0;
        for(int x: f) count += (x>0?1:0);
        Arrays.sort(f);

        int ans = 0;
        int i=0;
        for(;count > k; i++){
            if(f[i] == 0) continue;
            ans += f[i];
            count--;
        }

        return ans;
    }
}