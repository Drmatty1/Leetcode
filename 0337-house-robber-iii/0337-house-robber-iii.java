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

    int sol1(TreeNode r, boolean t){
        if(r == null)return 0;

        // if(dp.containsKey(r)) return dp.get(r);

        //skip
        int op1 = sol1(r.left,false)+sol1(r.right,false);

        //pick
        int op2 = 0;
        if(t == false) op2 = r.val + sol1(r.left,true)+sol1(r.right,true);

        int ans = Math.max(op1,op2);
        
        return ans;

    }

    //int[] : take, skip
    int[] dfs(TreeNode node) {
        if ( node == null ) {
            return new int[]{0,0};
        }

        int[] left = dfs(node.left);
        int[] right = dfs(node.right);

        int take = node.val + left[1] + right[1];
        int skip = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);

        return new int[]{take, skip};
    }

    public int rob(TreeNode root) {
        dp = new HashMap<>();
        // return sol(root);

        // return sol1(root, false);  // still need dp

        int []ans = dfs(root);
        return Math.max(ans[0], ans[1]);
    }
}