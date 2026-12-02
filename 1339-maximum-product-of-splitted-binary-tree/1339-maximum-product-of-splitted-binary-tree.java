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
    int s = 0;
    int minDiff = 1000000000;
    Map<TreeNode,Integer> dpSum ;

    int sum(TreeNode r){
        if(r==null) return 0;
        int ans = sum(r.left)+sum(r.right)+r.val;
        dpSum.put(r,ans);
        return ans;
    }

    void sol(TreeNode r){
        if(r == null) return ;
        int a = dpSum.get(r);
        int b = s - a;
        minDiff = Math.min(minDiff,Math.abs(b-a));
        sol(r.left);
        sol(r.right);
    }

    public int maxProduct(TreeNode root) {
        int M = 1000000007;
        dpSum = new HashMap<>();
        s = sum(root);
        sol(root);

        // x , x+diff 
        long a = (s-minDiff)/2;  
        long b = a+minDiff;
        // System.out.println(minDiff+" "+a+" "+b+" "+s);

        return (int)((a*b)%M);
    }
}