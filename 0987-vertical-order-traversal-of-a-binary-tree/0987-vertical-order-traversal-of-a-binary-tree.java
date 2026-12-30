/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    int inf = 1001;
    int min = inf;
    int max = -inf;
    void find(TreeNode r, int val){
        if(r==null) return ;
        min = Math.min(min,val);
        max = Math.max(max,val);
        find(r.left,val-1);
        find(r.right,val+1);
    }

    List<List<int[]>> ans;
    void sol(TreeNode r, int row, int col){
        if(r==null) return ;
        ans.get(col).add(new int[]{r.val,row});
        sol(r.left,row+1,col-1);
        sol(r.right,row+1,col+1);
    }
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        ans = new ArrayList<>();
        find(root,0);
        for(int i=min; i<=max; i++) ans.add(new ArrayList<>());
        
        sol(root,0,-min);
        for(List<int[]> l : ans) Collections.sort(l, 
            (a,b) -> {
                if(a[1]==b[1]) return a[0]-b[0];
                return a[1]-b[1];
            }
        );

        List<List<Integer>> res = new ArrayList<>();
        for(List<int[]> l : ans){
            List<Integer> temp = new ArrayList<>();
            for(int []arr: l){
                temp.add(arr[0]);
            }
            res.add(temp);
        }

        return res;
    }
}