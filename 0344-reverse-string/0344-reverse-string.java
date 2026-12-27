class Solution {
    void rev(char[]s, int i, int j){
        if(i>=j) return ;

        char t = s[i];
        s[i] = s[j];
        s[j] = t;

        rev(s,i+1,j-1);
    }
    public void reverseString(char[] s) {
        int j = s.length-1, i =0;
        rev(s,i,j);
    }
}