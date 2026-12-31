class Solution {

    class TrieNode {
        TrieNode[] child = new TrieNode[26];
        boolean isEnd = false;
    }
    TrieNode root;

    void insert(String word) {
        TrieNode current = root;
        for(char ch : word.toCharArray())
        {
            int index = ch - 'a';
            if(current.child[index] == null){
                current.child[index] = new TrieNode(); 
            }
            current= current.child[index];
        }
        current.isEnd = true;
    }

    void dfs(TrieNode curr, StringBuilder res, List<String> temp){
        if(curr==null || temp.size()>=3) return ;
        if(curr.isEnd){
            temp.add(new String(res));
        }
        for(int i=0; i<26; i++){
            res.append((char)(i+'a'));
            dfs(curr.child[i],res,temp);
            res.deleteCharAt(res.length()-1);
        }
    }

    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        root = new TrieNode();
        for(String s: products) insert(s);
        
        int n = searchWord.length();
        List<List<String>> ans = new ArrayList<>();
        TrieNode curr = root;
        char[]arr = searchWord.toCharArray();
        StringBuilder res = new StringBuilder();

        for(int i=0; i<n; i++){
            res.append(arr[i]);
            List<String> temp = new ArrayList<>();
            if(curr == null) {
                ans.add(temp);
                continue;
            }
            curr = curr.child[arr[i]-'a'];
            dfs(curr,res,temp);
            ans.add(temp);
        }

        return ans;
    }
}