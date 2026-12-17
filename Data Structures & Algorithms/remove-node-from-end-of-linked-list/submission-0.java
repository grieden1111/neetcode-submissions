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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int i = 0;

        ListNode lengthCounter = head;
        while (lengthCounter != null){
            lengthCounter = lengthCounter.next;
            i++;
        }

        int elementFromFront = i - n;

        int counter = 0;
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode trailing = dummy;
        ListNode cur = head;
        while (counter != elementFromFront){
            cur = cur.next;
            trailing = trailing.next;
            counter++;
        }
        trailing.next = cur.next;
        return dummy.next;
    }
}
