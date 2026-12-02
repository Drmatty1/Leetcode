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
    int max = -100000000;
    int sol(TreeNode r){
        if(r==null) return 0;

        int le = sol(r.left);
        int ri = sol(r.right);

        max = Math.max(max, le+ri+1);
        return 1+Math.max(le,ri);
    }
    public int diameterOfBinaryTree(TreeNode root) {
        sol(root);
        return max-1;
       
    }
}