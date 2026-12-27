class Solution {
    int sol(int i, char []arr){
        if(i<0) return 0;
        return (arr[i]-'A'+1) + 26*sol(i-1,arr);
    }
    public int titleToNumber(String columnTitle) {
        return sol(columnTitle.length()-1,columnTitle.toCharArray() );
    }
}