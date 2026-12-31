
import java.util.*;

class Solution {

    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word = null;
    }

    private TrieNode root;
    private List<String> result;

    public List<String> findWords(char[][] board, String[] words) {

        root = new TrieNode();
        result = new ArrayList<>();

        // Build Trie
        for (String word : words) {
            insert(word);
        }

        // Search board using DFS
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                dfs(board, i, j, root);
            }
        }

        return result;
    }

    private void insert(String word) {

        TrieNode current = root;

        for (char ch : word.toCharArray()) {

            int index = ch - 'a';

            if (current.children[index] == null) {
                current.children[index] = new TrieNode();
            }

            current = current.children[index];
        }

        current.word = word;
    }

    private void dfs(char[][] board, int row, int col,
                     TrieNode node) {

        char ch = board[row][col];

        if (ch == '#') {
            return;
        }

        int index = ch - 'a';

        TrieNode child = node.children[index];

        if (child == null) {
            return;
        }

        // Word found
        if (child.word != null) {
            result.add(child.word);

            // Avoid duplicate results
            child.word = null;
        }

        // Mark current cell as visited
        board[row][col] = '#';

        // Explore all 4 directions
        if (row > 0) {
            dfs(board, row - 1, col, child);
        }

        if (row < board.length - 1) {
            dfs(board, row + 1, col, child);
        }

        if (col > 0) {
            dfs(board, row, col - 1, child);
        }

        if (col < board[0].length - 1) {
            dfs(board, row, col + 1, child);
        }

        // Backtracking: restore character
        board[row][col] = ch;
    }
}

// class Solution {
//     int row ;
//     int col ;
//     char[][] board;
//     // Set<String> done;
//     List<String> ans;

//     class Trie {
//         class Node{
//             Node []child;
//             boolean end;
//             Node(){
//                 child = new Node[26];
//                 end = false;
//             }
//         }
//         Node root;
//         public Trie() {
//             root = new Node();
//         }
        
//         public void insert(String word) {
//             Node curr = root;
//             for(char c: word.toCharArray()){
//                 int idx = c-'a';
//                 if(curr.child[idx] == null){
//                     curr.child[idx] = new Node();
//                 }
//                 curr = curr.child[idx];
//             }
//             curr.end = true;
//         }
        
//         public void find() {
//             for(int i=0; i<row; i++){
//                 for(int j=0; j<col; j++){
//                     dfs(root.child[board[i][j]-'a'],i,j, new StringBuilder().append(board[i][j]));
//                 }
//             }
//         }
        
//         public void dfs(Node curr, int i, int j, StringBuilder temp) {

//             if(curr == null) return ;
//             if(curr.end){
//                 ans.add(new String(temp));
//                 curr.end = false;
//             }

//             char old = board[i][j];
//             board[i][j] = '#';

//             for(int []d: new int[][]{{0,1},{0,-1},{1,0},{-1,0}}){
//                 int ni = i+d[0],nj = j+d[1];
//                 if(ni>=0 && ni<row && nj>=0 && nj<col ){
//                     char next = board[ni][nj];
//                     if(next == '#') continue;
//                     temp.append(next);
//                     dfs(curr.child[next-'a'],ni,nj,temp);
//                     temp.deleteCharAt(temp.length()-1);
//                 }
//             }

//             board[i][j] = old;
//         }
//     }

//     public List<String> findWords(char[][] board, String[] words) {
//         row = board.length;
//         col = board[0].length;
//         this.board = board;

//         ans = new ArrayList<>();

//         Trie trie = new Trie();
//         for(String w: words) trie.insert(w);

//         trie.find();

//         return ans;
//     }
// }

