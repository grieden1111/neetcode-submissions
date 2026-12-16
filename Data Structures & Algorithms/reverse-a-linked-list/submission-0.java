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
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
		if (head == null) return prev;
		ListNode cur = head;
		
		while (cur.next != null) {
			ListNode tmp = cur.next;
			cur.next = prev;
            prev = cur;
			cur = tmp;
		}
		cur.next = prev;
		
		return cur;
    }
}
