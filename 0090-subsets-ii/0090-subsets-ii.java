class Solution {
    void solve( int[] nums, int i, List<List<Integer>>ans,List<Integer>t ){
        if( i == nums.length ){
            ans.add(new ArrayList(t));
            return;
        }

        // exclude
        int j = i+1;
        while(j<nums.length && nums[j] == nums[j-1]) j++;
        solve( nums, j, ans, t );

        //include
        t.add(nums[i]);
        solve( nums,i+1, ans, t );
        t.remove(t.size()-1);

    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>>ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        solve( nums,0,ans,temp );
        return ans;
    }
}