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

        // Find length
        int length = 0;
        ListNode temp = head;

        while (temp != null) {
            length++;
            temp = temp.next;
        }

        // If we have to remove the first node
        if (n == length) {
            return head.next;
        }

        // Find node before the node to delete
        temp = head;

        int skip = length - n;

        for (int i = 1; i < skip; i++) {
            temp = temp.next;
        }

        // Delete node
        temp.next = temp.next.next;

        return head;
    }
}