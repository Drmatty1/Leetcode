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

        for(int j=i; j<a.length; j++){
            swap(i,j,a);
            sol(a,i+1);
            swap(i,j,a);
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        ans = new ArrayList<>();
        sol(nums,0);
        return ans;
    }
}