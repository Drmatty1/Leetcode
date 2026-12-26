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
    TreeNode ss(TreeNode curr){
        TreeNode next = curr.right;
        TreeNode prev = curr;

        if(next.left == null){
            prev.right = next.right;
            return next;
        }

        while(next.left != null){
            prev = next;
            next = next.left;
        }

        prev.left = next.right;
        return next;
    }
    TreeNode sol(TreeNode root, int key){
        if(root == null) return null;

        if(key == root.val){
            if(root.right==null) return root.left;
            TreeNode s = ss(root);
            s.left = root.left;
            s.right = root.right;
            return s;
        }

        if(root.val > key){
            root.left = sol(root.left,key);
        }
        else root.right = sol(root.right,key);

        return root;
    }
    public TreeNode deleteNode(TreeNode root, int key) {
        return sol(root,key);
    }
}