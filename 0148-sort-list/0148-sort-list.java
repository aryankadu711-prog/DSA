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
    public ListNode sortList(ListNode head) {
        if (head==null||head.next==null)return head;
        ListNode temp=head;
        int len=0;

        while(temp!=null){
            temp=temp.next;
            len++;
        }
        temp=head;
        int arr[]= new int[len];
        for(int i=0;i<len;i++){
            arr[i]=temp.val;
            temp=temp.next;
        }
        Arrays.sort(arr);
        ListNode dummy=new ListNode(0);
        ListNode curr=dummy;
        for(int i=0;i<arr.length;i++){
            ListNode temp1=new ListNode(arr[i]);
            curr.next=temp1;
            curr=curr.next;
        }
        return dummy.next;
    }
}