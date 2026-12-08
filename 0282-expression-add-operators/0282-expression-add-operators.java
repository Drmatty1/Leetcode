class Solution {
    List<String> ans;
    String s;
    int target;
    int n;
    String []op = {"*","+","-"};

    long evaluate(String s) {
        long result = 0;
        long num = 0;
        long prev = 0;

        char operator = '+';

        for (int i = 0; i <= s.length(); i++) {
            char ch = (i == s.length()) ? '+' : s.charAt(i);

            if (i < s.length() && Character.isDigit(ch)) {
                num = num * 10 + (ch - '0');
                continue;
            }

            if (operator == '+') {
                result += prev;
                prev = num;
            }
            else if (operator == '-') {
                result += prev;
                prev = -num;
            }
            else if (operator == '*') {
                prev = prev * num;
            }

            operator = ch;
            num = 0;
        }

        return result + prev;
    }

    void sol(int i, String temp){
        if(i==n){
            if(evaluate(temp)==target) ans.add(temp);
            return ;
        }
        for(int j=i; j<n; j++){

            if(j > i && s.charAt(i) == '0') break;
            
            String sub = s.substring(i, j + 1);

            // First operand: no operator
            if (i == 0) {
                sol(j + 1, sub);
            }
            else {
                for (String o : op) {
                    sol(j + 1, temp + o + sub);
                }
            }
        }
    }
    public List<String> addOperators(String num, int target) {
        s = num;
        this.target = target;
        n = s.length();
        ans = new ArrayList<>();
        sol(0,"");
        return ans;
    }
}