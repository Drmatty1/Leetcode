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
    int cameras = 0;

    // 0: uncovered | 1: has camera | 2: covered (no camera)
    private int dfs(TreeNode node) {
        if (node == null) return 2;

        int left = dfs(node.left);
        int right = dfs(node.right);

        // 1. At least one child is uncovered -> must place camera here
        if (left == 0 || right == 0) {
            cameras++;
            return 1;
        }

        // 2. At least one child has a camera -> this node is now covered
        if (left == 1 || right == 1) {
            return 2;
        }

        // 3. Both children are covered without cameras -> leave this node for its parent
        return 0;
    }

    public int minCameraCover(TreeNode root) {
        if (dfs(root) == 0) {
            cameras++;
        }
        return cameras;
    }
}