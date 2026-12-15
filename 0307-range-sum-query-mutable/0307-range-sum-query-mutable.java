class NumArray {
    
    class BIT{
        int []T;
        int n;
        BIT(int n){
            T = new int[n];
            this.n = n;
        }
        void update(int i, int val){
            while(i<n){
                T[i] += val;
                i += i&-i;
            }
        }
        int query(int i){
            int sum = 0;
            while(i>0){
                sum += T[i];
                i -= i&-i;
            }
            return sum;
        }
    }
    BIT f ;
    int []a;

    public NumArray(int[] nums) {
        a = nums;
        f = new BIT(nums.length+1);
        for(int i=0; i<nums.length; i++) f.update(i+1,nums[i]);
    }
    
    public void update(int index, int val) {
        f.update(index+1, val - a[index] );
        a[index] = val;
    }
    
    public int sumRange(int left, int right) {
        return f.query(right+1)-f.query(left);
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * obj.update(index,val);
 * int param_2 = obj.sumRange(left,right);
 */