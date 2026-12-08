class Solution {
    List<String> res = new ArrayList<>();

    void dfs(int O, int C, String cur){
        if(O==0 && C==0){
            res.add(cur);
            return ;
        }
        if(O>0) dfs(O-1,C,cur+"(");
        if(C>O) dfs(O,C-1,cur+")");
    }
    public List<String> generateParenthesis(int n) {
        if(n==1) return List.of("()");

        dfs(n,n,"");
        
        return res;
    }
}