class Solution {
    public boolean canJump(int[] nums) {
        
        int i=0;
        int nextJump = 0;
        int far = 0;

        while(i<nums.length-1){
            
            for(int t=i+1; t<=i+nums[i] && t<nums.length; t++){
                if(far <= t+nums[t]){
                    far = t+nums[t];
                    nextJump = t;
                }
                // if(far >= nums.length-1) return true;
            }

            if(i+nums[i] >= nums.length-1) return true;

            if( i == nextJump) return false;
            i = nextJump;
        }
        return true;
    }
}   