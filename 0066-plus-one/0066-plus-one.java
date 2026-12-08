class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length;

        //pruning
        if(digits[n-1] != 9){
            digits[n-1] ++;
            return digits;
        }

        int carry = 1;
        for(int i=n-1; i>=0; i--){
            int curr = digits[i]+carry;
            digits[i] = curr%10;
            carry = curr/10;
        }

        if(carry == 0) return digits;

        int []res = new int[n+1];
        res[0] = carry;
        for(int i=1; i<=n; i++) res[i] = digits[i-1];

        return res;
    }
}