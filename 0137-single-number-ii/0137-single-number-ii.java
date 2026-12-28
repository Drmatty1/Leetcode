class Solution {
    public int singleNumber(int[] nums) {
        int []bits= new int[32];
        for(int e: nums){
            for(int b=0; b<32; b++){
                bits[b] += (1&(e>>b));
            }
        }

        int res = 0;
        for(int b=0; b<32; b++){
            if( (bits[b]%3) == 1 ){
                res = res|(1<<b);
            }
        }

        return res;
        
    }
}