/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/

class Solution {
    Node sol(Node head){
        if(head.next == null){
            if(head.child == null) return head;
            Node tail = sol(head.child);
            tail.next = null;
            head.next = head.child;
            head.child.prev = head;
            head.child = null;
            return tail;
        }

        while(head.next != null){
            if(head.child == null){
                head = head.next;
                continue;
            }

            Node tail = sol(head.child);
            Node child = head.child;
            
            tail.next = head.next;
            tail.next.prev = tail;

            head.next = child;
            child.prev = head;

            head.child = null;

            head = tail;
        }

        return sol(head);
    }
    public Node flatten(Node head) {
        if(head == null )return head;
        
        sol(head);
        return head;
    }
}










