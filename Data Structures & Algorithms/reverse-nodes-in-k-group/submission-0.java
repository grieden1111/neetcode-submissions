/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode cur = head;
        int counter = 0;
        //get size of list
        while (cur != null){
            counter++;
            cur = cur.next;
        }

        //how many times we should do the reversing
        int total = counter/k;
        int nodesLeftToReverse = k;
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode start = dummy;
        ListNode trailing = dummy;
        cur = head;
        while (total > 0){
            ListNode tmp = cur.next;
            cur.next = trailing;
            trailing = cur;
            cur = tmp;
            nodesLeftToReverse--;
            if (nodesLeftToReverse <= 0){
                total--;
                nodesLeftToReverse = k;
                tmp = start.next;
                start.next = trailing;
                tmp.next = cur;
                trailing = tmp;
                start = tmp;
            }
        }

        return dummy.next;
    }
}
