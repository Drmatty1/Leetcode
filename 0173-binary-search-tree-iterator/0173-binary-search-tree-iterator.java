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
class BSTIterator {
    Deque<TreeNode> stack ;
    public BSTIterator(TreeNode root) {
        stack = new ArrayDeque<>();
        stack.push(root);
    }
    
    public int next() {
        while(stack.peek().left != null){
            stack.push(stack.peek().left);
        }
        TreeNode node = stack.poll();
        if(hasNext()) stack.peek().left = null;
        if(node.right != null) stack.push(node.right);
        return node.val;
    }
    
    public boolean hasNext() {
        return !stack.isEmpty();
    }
}

/**
 class BSTIterator {
    Deque<TreeNode> stack ;
    public BSTIterator(TreeNode root) {
        stack = new ArrayDeque<>();
        pushAllLeft(root);
    }
    
    public int next() {
        TreeNode node = stack.poll();
        pushAllLeft(node.right);
        return node.val;
    }
    
    public boolean hasNext() {
        return !stack.isEmpty();
    }

    private void pushAllLeft(TreeNode root){
        while(root!=null){
            stack.push(root);
            root = root.left;
        }
    }
}
 */