class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;

        long ans = -(int)1e5;
        List<Integer> arr = new ArrayList<>();
        for(int i=0; i<2; i++){
            arr.add(nums[i]);
        }
        for(int i=n-1; i>=Math.max(2,n-2); i--){
            arr.add(nums[i]);
        }
        arr.add((int)(1e5));

        int l = arr.size();
        for(int i=0; i<l; i++){
            for(int j=i+1; j<l; j++){
                for(int k=j+1; k<l; k++){
                    ans = Math.max(ans,1L*arr.get(i)*arr.get(j)*arr.get(k));
                }
            }
        }

        arr.remove(l-1);
        arr.add(-(int)(1e5));
        for(int i=0; i<l; i++){
            for(int j=i+1; j<l; j++){
                for(int k=j+1; k<l; k++){
                    ans = Math.max(ans,1L*arr.get(i)*arr.get(j)*arr.get(k));
                }
            }
        }

        return ans;
    }
}