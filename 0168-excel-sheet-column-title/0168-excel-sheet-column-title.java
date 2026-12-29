class Solution {
    public String convertToTitle(int columnNumber) {
        StringBuilder s = new StringBuilder();
        int t = columnNumber;
        while(t>0){
            char c = (char)((t-1)%26+'A');
            s.append(c);
            t -= (t-1)%26;
            t /= 26;
            System.out.println(c+" "+t);
        }
        return new String(s.reverse());
    }
}