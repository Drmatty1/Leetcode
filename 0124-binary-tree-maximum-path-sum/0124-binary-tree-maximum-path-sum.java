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
    int inf = 100000000;
    // int[]  best path sum, best ans
    int[] sol(TreeNode r){
        if(r == null) return new int[]{-inf,-inf};

        int []left = sol(r.left);
        int []right = sol(r.right);

        int curr = r.val;
        int bestPathSum = Math.max(
                            r.val, Math.max(r.val+left[0],r.val+right[0])
                          );
        int bestAns = Math.max(bestPathSum,r.val+left[0]+right[0]);
        bestAns = Math.max( bestAns , Math.max(left[1], right[1]) );

        return new int[]{bestPathSum,bestAns};
    }
    public int maxPathSum(TreeNode root) {
        return sol(root)[1];
    }
}