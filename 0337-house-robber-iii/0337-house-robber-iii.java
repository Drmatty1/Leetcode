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
    Map<TreeNode,Integer> dp ;
    int sol(TreeNode r){
        if(r == null)return 0;

        if(dp.containsKey(r)) return dp.get(r);

        //skip
        int op1 = sol(r.left)+sol(r.right);

        //pick
        int op2 = r.val;
        if(r.left != null) op2 += sol(r.left.left)+sol(r.left.right);
        if(r.right != null) op2 += sol(r.right.left)+sol(r.right.right);

        int ans = Math.max(op1,op2);
        dp.put(r,ans);
        return ans;

    }
    public int rob(TreeNode root) {
        dp = new HashMap<>();
        return sol(root);
    }
}