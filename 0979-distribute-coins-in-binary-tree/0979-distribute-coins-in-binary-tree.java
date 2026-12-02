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
    int ans ;
    int sol(TreeNode r){
        if(r == null)return 0;

        int curr = r.val + sol(r.left)+sol(r.right);

        ans += Math.abs(curr-1);
        return curr-1;
    }
    public int distributeCoins(TreeNode root) {
        ans = 0;
        sol(root);
        return ans;
    }
}