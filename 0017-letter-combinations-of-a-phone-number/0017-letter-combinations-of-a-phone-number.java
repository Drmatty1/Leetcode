class Solution {
    public List<String> letterCombinations(String digits) {
        String []keys = {"abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        List<String> ans = new ArrayList<>();
        ans.add("");
        for(char d: digits.toCharArray()){
            int idx = d-'0'-2;

            List<String> res = new ArrayList<>();
            for(String c: keys[idx].split("")){
                for(String s: ans){
                    res.add(s+c);
                }
            }
            ans = res;
        }

        return ans;
    }
}