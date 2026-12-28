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
    int inf = (int)1e8;
    int min = inf;

    int[] sol(TreeNode root){
        if(root==null) return new int[]{-inf,inf};
        if(root.left==null && root.right==null) return new int[]{root.val,root.val};

        int []l = sol(root.left);
        int []r = sol(root.right);

        int c = root.val;
        int a = Math.abs(c-l[1]);
        int b = Math.abs(c-r[0]);

        min = Math.min(min,Math.min(a,b));

        return new int[]{(l[0]==-inf?c:l[0]),(r[1]==inf?c:r[1])};
    }
    public int getMinimumDifference(TreeNode root) {
        sol(root);
        return min;
    }
}