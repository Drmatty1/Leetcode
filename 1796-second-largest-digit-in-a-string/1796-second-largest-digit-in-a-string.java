class Solution {
    public int secondHighest(String s) {
        int a = -1, b = -1;
        for(char c: s.toCharArray()){
            if(c<='9'&&c>='0'){
                int e = c-'0';
                if(e>a){
                    b=a;
                    a=e;
                }
                else if(e>b && e!=a){
                    b=e;
                }
            }
        }
        return b;
    }
}