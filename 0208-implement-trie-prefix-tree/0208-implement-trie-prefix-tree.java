class Trie {
    class Node{
        Node []child;
        boolean end;
        Node(){
            child = new Node[26];
            end = false;
        }
    }
    Node root;
    public Trie() {
        root = new Node();
    }
    
    public void insert(String word) {
        Node curr = root;
        for(char c: word.toCharArray()){
            int idx = c-'a';
            if(curr.child[idx] == null){
                curr.child[idx] = new Node();
            }
            curr = curr.child[idx];
        }
        curr.end = true;
    }
    
    public boolean search(String word) {
        Node curr = root;
        for(char c: word.toCharArray()){
            int idx = c-'a';
            if(curr.child[idx] == null){
                return false;
            }
            curr = curr.child[idx];
        }
        return (curr.end==true) ;
    }
    
    public boolean startsWith(String prefix) {
        Node curr = root;
        for(char c: prefix.toCharArray()){
            int idx = c-'a';
            if(curr.child[idx] == null){
                return false;
            }
            curr = curr.child[idx];
        }
        return true ;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */