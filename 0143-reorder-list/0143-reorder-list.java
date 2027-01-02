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
        ListNode slow=head;
        ListNode fast=head;
        while(fast.next!=null&&fast.next.next!=null){
            fast=fast.next.next;
            slow=slow.next;
        }
        ListNode newhead=reverse(slow.next);
        slow.next = null;
        ListNode f=head;
        ListNode s=newhead;
        while(s!=null){
            ListNode temp=f.next;
            ListNode temp2 = s.next;

            f.next=s;
            s.next=temp;

            f=temp;
            s=temp2;
        }
    }
    public ListNode reverse(ListNode temp){
        ListNode prev=null;
        ListNode curr=temp;
        ListNode next=null;
        while(curr!=null){
                next=curr.next;
                curr.next=prev;
                prev=curr;
                curr=next;
        }
        return prev;
    }
}