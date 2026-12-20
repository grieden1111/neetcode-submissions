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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);

        int carry = 0;

        ListNode cur = dummy;

        while (l1 != null && l2 != null){
            int sum = l1.val + l2.val + carry;
            if (sum > 9) {
                sum -= 10;
                carry = 1;
            } else {
                carry = 0;
            }
            ListNode node = new ListNode (sum);
            cur.next = node;
            cur = cur.next;
            l1 = l1.next;
            l2 = l2.next;
        }

        while (l1 != null){
            int sum = l1.val + carry;
            if (sum > 9) {
                sum -= 10;
                carry = 1;
            } else {
                carry = 0;
            }
            ListNode node = new ListNode (sum);
            cur.next = node;
            cur = cur.next;
            l1 = l1.next;
        }
        while (l2 != null) {
            int sum = l2.val + carry;
            if (sum > 9){
                sum -= 10;
                carry = 1;
            } else{
                carry = 0;
            }
            ListNode node = new ListNode (sum);
            cur.next = node;
            cur = cur.next;
            l2 = l2.next;
        }

        if (carry == 1) {
            ListNode node = new ListNode (1);
            cur.next = node;
            }
        return dummy.next;
    }
}
