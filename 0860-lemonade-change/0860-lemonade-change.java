class Solution {
    public boolean lemonadeChange(int[] bills) {
        // Arrays.sort(bills);
        int five=0,ten=0;
        for(int c: bills){
            if(c==5) five++;
            else if(c==10){
                five--;
                if(five<0) return false;
                ten++;
            }
            else{
                if( five>0 && ten>0 ){
                    five--;
                    ten--;
                }
                else if(five>=3) five-=3;
                else return false;
            }
        }
        return true;
    }
}