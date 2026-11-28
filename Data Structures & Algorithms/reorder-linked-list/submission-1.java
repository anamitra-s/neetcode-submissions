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
    public void reorderList(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        //Find the middle -- Second half is always smaller
        while (fast != null &&  fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }
        //Reverse the second half
        ListNode prev = null;
        ListNode curr = slow.next;
        //Cut the first half
        slow.next = null;
        while (curr != null) {
            ListNode nextTemp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextTemp;
        }

        ListNode p1 = head;
        ListNode p2 = prev;
        //Slow Fast Split
        while (p2 != null) {
            ListNode p1Temp = p1.next;
            ListNode p2Temp = p2.next;
            p1.next = p2;
            p2.next = p1Temp;
            p1 = p1Temp;
            p2 = p2Temp;

        }
    }
}
