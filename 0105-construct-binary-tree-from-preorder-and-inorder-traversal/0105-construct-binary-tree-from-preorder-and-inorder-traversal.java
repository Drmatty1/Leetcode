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
    Map<Integer, Integer> map = new HashMap<>();
    int idx;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }
        
        idx = 0;
        return build(preorder, 0, inorder.length - 1);
    }

     private TreeNode build(int[] preorder, int s, int e) {
        if (s > e) return null;

        // 1. Pick root from the end of preorder
        int curr = preorder[idx++];

        TreeNode root = new TreeNode(curr);

        // 2. Find root position in inorder
        int id = map.get(curr);

        // 4. Build left subtree
        root.left = build(preorder, s, id - 1);

        // 3. Build right subtree first
        root.right = build(preorder, id + 1, e);

        return root;
    }
}

// class Solution {

//     Map<Integer, Integer> map = new HashMap<>();
//     int preIndex = 0;

//     public TreeNode buildTree(int[] preorder, int[] inorder) {

//         // Store value -> index in inorder
//         for (int i = 0; i < inorder.length; i++) {
//             map.put(inorder[i], i);
//         }

//         preIndex = 0;

//         return construct(preorder, 0, inorder.length - 1);
//     }

//     TreeNode construct(int[] preorder, int inLeft, int inRight) {

//         // No elements in this subtree
//         if (inLeft > inRight)
//             return null;

//         // First available preorder element is the root
//         int rootVal = preorder[preIndex++];
//         TreeNode root = new TreeNode(rootVal);

//         // Find root position in inorder
//         int mid = map.get(rootVal);

//         // Construct left and right subtrees
//         root.left = construct(preorder, inLeft, mid - 1);
//         root.right = construct(preorder, mid + 1, inRight);

//         return root;
//     }
// }
