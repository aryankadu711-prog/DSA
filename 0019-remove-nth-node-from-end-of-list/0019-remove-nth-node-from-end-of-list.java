// class ListNode {
//     int val;
//     ListNode next;
//     ListNode() {}
//     ListNode(int val) { this.val = val; }
//     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
// }

class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode temp=head;
        int count=0;
        while(temp!=null){
            temp=temp.next;
            count++;
        }
        int c=count-n;
        if(c == 0) {
            return head.next;
        }
        temp=head;
        for(int i=1;i<c;i++){
            temp=temp.next;
        }
        temp.next=temp.next.next;
        return head;
    }
}