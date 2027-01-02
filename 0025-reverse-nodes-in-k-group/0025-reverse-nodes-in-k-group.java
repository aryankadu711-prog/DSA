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
        ListNode temp = head;
        ListNode prev = null;
        while (temp != null) {
            ListNode kth = temp;

            for (int i = 1; i < k; i++) {
                if (kth.next == null)
                    return head;
                kth = kth.next;
            }
            ListNode nextn = kth.next;
            kth.next = null;
            ListNode newhead = reverse(temp);
            if(prev == null) {
                head = newhead;
            }
            else {
                prev.next = newhead;
            }
            prev = temp;
            temp.next = nextn;
            temp = temp.next;
        }
        return head;
    }

    public ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        ListNode next = null;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
}