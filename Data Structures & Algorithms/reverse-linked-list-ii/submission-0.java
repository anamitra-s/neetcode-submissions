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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode temp = new ListNode(0, head);
        ListNode curr = head;
        ListNode firstTail = temp;

        for (int i = 0; i < left - 1; i++) {
            firstTail = curr;
            curr = curr.next;
        }
        ListNode subTail = curr;
        ListNode prev = null;
        ListNode next = null;

        for (int i = 0; i < right - left + 1; i++) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
           
        }

        firstTail.next = prev;
        subTail.next = curr;

        return temp.next;
    }
}