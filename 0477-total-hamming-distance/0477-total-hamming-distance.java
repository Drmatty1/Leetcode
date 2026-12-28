class Solution {
    public int totalHammingDistance(int[] nums) {
        int[]bit = new int[32];
        for(int e: nums){
            for(int i=0; i<32; i++){
                bit[i] += (1&(e>>i));
            }
        }

        int ans=0;
        int n = nums.length;
        for(int e: nums){
            for(int i=0; i<32; i++){
                int currBit = (1&(e>>i));
                if(currBit == 1) ans += n-bit[i];
                else ans += bit[i];
            }
        }

        return (ans>>1);
    }
}