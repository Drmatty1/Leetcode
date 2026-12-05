class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        char []arr  = s.toCharArray();

        for(char c: arr){
            if(!st.isEmpty() && (Math.abs(st.peek()-c) == 1 || Math.abs(st.peek()-c) == 25 )){
                st.pop();
            }
            else st.push(c);
        }

        int len = st.size();
        char []res = new char[len];
        System.out.println(len);
        for(int i=len-1; i>=0; i--) res[i] = st.pop();

        return new String(res);
    }
}