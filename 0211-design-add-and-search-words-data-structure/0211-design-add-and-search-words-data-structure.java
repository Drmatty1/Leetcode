class WordDictionary {
    class Trie{
        class Node{
            Node []child;
            boolean isEnd;
            Node(){
                child = new Node[26];
                isEnd = false;
            }
        }
        Node root;
        Trie(){
            root = new Node();
        }
        void insert(String word){
            Node curr = root;
            for(char c: word.toCharArray()){
                int idx = c-'a';
                if(curr.child[idx] == null){
                    curr.child[idx] = new Node();
                }
                curr = curr.child[idx];
            }
            curr.isEnd = true;
        }
        boolean search(String word){
            return dfs(root,word,0);
        }
        boolean dfs(Node curr, String word, int i){
            
            if(curr == null) return false;
            if(i==word.length()) return curr.isEnd;

            if(word.charAt(i) != '.')
                return dfs(curr.child[word.charAt(i)-'a'],word,i+1);

            boolean res = false;

            for(char c='a'; c<='z'; c++){
                res |= dfs(curr.child[c-'a'],word,i+1);
            }

            return res;
        }
    }
    Trie trie;
    public WordDictionary() {
        trie = new Trie();
    }
    
    public void addWord(String word) {
        trie.insert(word);
    }
    
    public boolean search(String word) {
        return trie.search(word);
    }
}

/**
 class WordDictionary {
    Set<String> set;

    public WordDictionary() {
        set = new HashSet<>();
    }
    
    public void addWord(String word) {
        set.add(word);
    }
    
    public boolean search(String word) {
        int i=-1,j=-1;
        int n = word.length();
        for(int k=0; k<n; k++){
            char c = word.charAt(k);
            if(c=='.'){
                if(i<0) i = k;
                else{ 
                    j=k;
                    break;
                }
            }
        }

        StringBuilder temp = new StringBuilder(word);

        if(i>=0 && j>=0){
            for(int p=0; p<26; p++){
            
                temp.setCharAt(i,(char)(p+'a'));
                for(int q=0; q<26; q++){
                    char old2 = temp.charAt(j);
                    temp.setCharAt(j,(char)(q+'a'));
                    if(set.contains(temp.toString())) return true;
                    
                }
               
            }
        }
        if(i>=0){
            for(int p=0; p<26; p++){
                
                temp.setCharAt(i,(char)(p+'a'));
                if(set.contains(temp.toString())) return true;
        
            }
        }
        else {
            if(set.contains(temp.toString())) return true;
        }
      
        return false;
    }
}

 */