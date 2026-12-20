/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {

        Node cur = head;
        Node dummy = new Node(0);
        Node trailing = dummy;
        //node node == current node, and random node it points to.
        Hashtable<Node, Node> table = new Hashtable<>();
        //should make a new linked list copy
        while (cur != null){
            Node node = new Node(cur.val);
            trailing.next = node;
            table.put(cur, node);
            cur = cur.next;
            trailing = trailing.next;
        }
        trailing = dummy.next;
        cur = head;
        while (trailing != null){
            trailing.random = (cur.random != null) ? table.get(cur.random) : null;
            trailing = trailing.next;
            cur = cur.next;
        }
        
        return dummy.next;
    }
}
