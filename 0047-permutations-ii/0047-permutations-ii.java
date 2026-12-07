class Solution {
    List<List<Integer>> ans;
    void swap(int i, int j, int []a){
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
    void sol(int []a, int i){
        if(i==a.length){
            ans.add(
                Arrays.stream(a).boxed().collect(Collectors.toList())
            );
            return ;
        }
        boolean []vis = new boolean[32];
        for(int j=i; j<a.length; j++){
            if(vis[a[j]+10] ) continue;
            vis[a[j]+10] = true;
            swap(i,j,a);
            sol(a,i+1);
            swap(i,j,a);
        }
    }
    public List<List<Integer>> permuteUnique(int[] nums) {
        // Arrays.sort(nums);
        ans = new ArrayList<>();
        sol(nums,0);
        return ans;
    }
}