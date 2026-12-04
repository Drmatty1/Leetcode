class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        
        int [][]a = new int[n][2];
        for(int i=0; i<n; i++){
            a[i][0] = nums[i];
            a[i][1] = i;
        }
        Arrays.sort(a, (p,q)->p[0]-q[0]);

        int i=0, j =n-1;
        while(i<j){
            if(a[i][0] + a[j][0] > target){
                j--;
            }
            else if(a[i][0] + a[j][0] < target) i++;
            else return new int[]{a[i][1],a[j][1]};
        }
        return new int[]{-1,-1};
    }
}