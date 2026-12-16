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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
    
        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;

        ListNode red = list1;
        ListNode blue = list2;
        while (red != null && blue != null){
            if (red.val <= blue.val){
                cur.next = red;
                red = red.next;
            } else{
                cur.next = blue;
                blue = blue.next;
            }
            cur = cur.next;
        }

        if (red != null){
            cur.next = red;
        } else{
            cur.next = blue;
        }
        
        return dummy.next;
    }
}