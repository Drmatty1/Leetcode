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
    int maxSum = Integer.MIN_VALUE;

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

    int maxGain(TreeNode node) {
        if (node == null) return 0;

        // Ignore negative subtree contributions by clamping at 0
        int leftGain = Math.max(0, maxGain(node.left));
        int rightGain = Math.max(0, maxGain(node.right));

        // 1. Update global answer with the path turning at `node`
        int currentArch = node.val + leftGain + rightGain;
        maxSum = Math.max(maxSum, currentArch);

        // 2. Return the best single branch upward to `node`'s parent
        return node.val + Math.max(leftGain, rightGain);
    }

    public int maxPathSum(TreeNode root) {
        // return sol(root)[1];

        maxGain(root);
        return maxSum;
    }
}