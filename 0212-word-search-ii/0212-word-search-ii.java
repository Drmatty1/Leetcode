
class Solution {
    int row ;
    int col ;
    char[][] board;
    Set<String> done;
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
        
        public void find() {
            for(int i=0; i<row; i++){
                for(int j=0; j<col; j++){
                    dfs(root.child[board[i][j]-'a'],i,j, new StringBuilder().append(board[i][j]));
                }
            }
        }
        
        public void dfs(Node curr, int i, int j, StringBuilder temp) {

            if(curr == null) return ;
            if(curr.end){
                done.add(new String(temp));
            }

            char old = board[i][j];
            board[i][j] = '#';

            for(int []d: new int[][]{{0,1},{0,-1},{1,0},{-1,0}}){
                int ni = i+d[0],nj = j+d[1];
                if(ni>=0 && ni<row && nj>=0 && nj<col ){
                    char next = board[ni][nj];
                    if(next == '#') continue;
                    temp.append(next);
                    dfs(curr.child[next-'a'],ni,nj,temp);
                    temp.deleteCharAt(temp.length()-1);
                }
            }

            board[i][j] = old;
        }
    }

    public List<String> findWords(char[][] board, String[] words) {
        row = board.length;
        col = board[0].length;
        this.board = board;

        done = new HashSet<>();

        Trie trie = new Trie();
        for(String w: words) trie.insert(w);

        trie.find();

        return new ArrayList<>(done);
    }
}

