class Solution {
    List<String> ans ;
    Set<String> set;
    int n;
    void sol(String s, int i, String res){
        if(i==n){
            ans.add(res);
            return ;
        }

        for(int j=i; j<Math.min(n, i + 10); j++){
            String sub = s.substring(i,j+1);
            if(set.contains(sub)){
                String newString = (res=="")?sub:(res+" "+sub);
                sol(s, j+1, newString);
            }
        }
    }
    public List<String> wordBreak(String s, List<String> wordDict) {
        n = s.length();
        ans = new ArrayList<>();
        set = new HashSet<>();
        for(String w: wordDict) set.add(w);

        sol(s, 0, "");

        return ans;
    }
}