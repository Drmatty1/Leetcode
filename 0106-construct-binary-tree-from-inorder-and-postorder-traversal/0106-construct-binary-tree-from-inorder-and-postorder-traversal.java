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
    private int inorderIdx;
    private int postorderIdx;

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        inorderIdx = inorder.length - 1;
        postorderIdx = postorder.length - 1;
        return build(inorder, postorder, null);
    }

    private TreeNode build(int[] inorder, int[] postorder, Integer bound) {
        if (inorderIdx < 0 || (bound != null && inorder[inorderIdx] == bound)) {
            return null;
        }

        int rootVal = postorder[postorderIdx--];
        TreeNode root = new TreeNode(rootVal);

        // 先构造右子树
        root.right = build(inorder, postorder, rootVal);

        // 弹出当前根
        inorderIdx--;

        // 再构造左子树
        root.left = build(inorder, postorder, bound);

        return root;
    }
}
// class Solution {
//     Map<Integer,Integer> map ;
//     int []in;
//     int []post;
//     TreeNode sol(int i, int j, int p, int q){
//         if(i>j) return null;
        
//         int val = post[j];
//         int idx = map.get(val);
//         int x = i + (idx-p);

//         TreeNode root = new TreeNode(val);

//         root.left = sol(i,x-1,p,idx-1);
//         root.right = sol(x,j-1,idx+1,q);
//         return root;
//     }
//     public TreeNode buildTree(int[] inorder, int[] postorder) {
//         int n = inorder.length;
//         map = new HashMap();
//         for(int i=0; i<n; i++) map.put(inorder[i],i);
//         in = inorder;
//         post = postorder;

//         return sol(0,n-1, 0, n-1);
//     }
// }