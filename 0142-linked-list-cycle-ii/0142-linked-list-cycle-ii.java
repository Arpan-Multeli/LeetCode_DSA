/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        ListNode curr = head;
        ListNode prev = head;

        while (curr != null && curr.next != null) {
            prev = prev.next;
            curr = curr.next.next;

            if (curr == prev) {
                while (head != prev) {
                    head = head.next;
                    prev = prev.next;
                }
                return head;
            }
        }

        return null;
    }
}