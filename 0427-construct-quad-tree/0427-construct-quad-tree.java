/*
// Definition for a QuadTree node.
class Node {
    public boolean val;
    public boolean isLeaf;
    public Node topLeft;
    public Node topRight;
    public Node bottomLeft;
    public Node bottomRight;

    
    public Node() {
        this.val = false;
        this.isLeaf = false;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }
    
    public Node(boolean val, boolean isLeaf) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }
    
    public Node(boolean val, boolean isLeaf, Node topLeft, Node topRight, Node bottomLeft, Node bottomRight) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
    }
}
*/

class Solution {
    int [][]a;
    Node sol(int i, int j, int n){
        
        // System.out.println(i+" "+j+" "+n);
        int zero = 0;
        for(int p=i; p<i+n; p++){
            for(int q=j; q<j+n; q++){
                if(a[p][q] == 0) zero++;
            }
        }
        if(zero == 0 || zero == n*n) 
            return new Node((a[i][j]==1)?true:false,true);

        Node curr = new Node(true,false);

        int size = n/2;
        // System.out.println(i+" "+j+" "+n+" "+size);
        curr.topLeft = sol(i,j,n/2);
        curr.topRight = sol(i,j+size,n/2);
        curr.bottomLeft = sol(i+size,j,n/2);
        curr.bottomRight = sol(i+size,j+size,n/2);

        return curr;
    }
    public Node construct(int[][] grid) {
        a = grid;

        return sol(0,0,a.length);
    }
}




















