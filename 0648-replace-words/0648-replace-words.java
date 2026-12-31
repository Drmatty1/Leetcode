class Solution {
    class TrieNode {
        TrieNode[] child = new TrieNode[26];
        boolean isEnd = false;
    }
    private TrieNode root;
    public void insert(String word) {
        TrieNode current = root;
        for(char ch : word.toCharArray()){
            int index = ch - 'a';
            if(current.child[index] == null)
            {
                current.child[index] = new TrieNode(); 
            }
            current= current.child[index];
        }
        current.isEnd = true;
    }
    
    public String replaceWords(List<String> dictionary, String sentence) {
        root = new TrieNode();
        for(String w: dictionary) insert(w);

        String[]arr = sentence.split(" ");
        StringBuilder res = new StringBuilder();
        for(String s: arr){
            res.append(" ");

            TrieNode curr = root;
            int j=0;
            for( ;j<s.length(); j++) {
                curr = curr.child[s.charAt(j)-'a'];
                if(curr == null || curr.isEnd ) break;
            }
            
            if(curr==null || curr.isEnd==false) res.append(s);
            else{
                res.append(s.substring(0,j+1));
            }
        }

        return res.toString().trim();
    }
}