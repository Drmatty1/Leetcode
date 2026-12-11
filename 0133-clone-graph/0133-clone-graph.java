/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    Map<Integer,Node> dp ;

    Node sol(Node curr){

        Node clone = new Node(curr.val);
        dp.put(curr.val,clone);

        for(Node next: curr.neighbors){
            if(dp.containsKey(next.val)){
                clone.neighbors.add(dp.get(next.val));
            }
            else{
                clone.neighbors.add(sol(next));
            }
        }
        return clone;
    }

    public Node cloneGraph(Node node) {
        if(node == null) return node;
        dp = new HashMap<>();
        return sol(node);
    }
}