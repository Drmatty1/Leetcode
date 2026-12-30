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
    int height (TreeNode r, boolean isLeft){
        if(r==null) return 0;
        if(isLeft) return 1+height(r.left,isLeft);
        return 1+height(r.right,isLeft);
    }
    int sol(TreeNode root){
        if(root == null ) return 0;

        //work
        int l = height(root,true);
        int r = height(root,false);
        if(l==r) return (1<<l)-1;

        return 1+sol(root.left)+sol(root.right);
    }
    public int countNodes(TreeNode root) {  
        return sol(root);
    }
}

// O(n)
// public int countNodes(TreeNode root) {
//     if(root == null) return 0;
//     int l = countNodes(root.left);
//     int r = countNodes(root.right);
//     return l+r+1;
// }