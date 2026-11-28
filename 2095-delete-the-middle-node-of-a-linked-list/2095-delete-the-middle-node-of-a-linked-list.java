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
    public ListNode deleteMiddle(ListNode head) {
        int length=0;
        ListNode temp=head;
        if(head.next == null) return null;
        while(temp!=null){
            temp=temp.next;
            length++;
        }
        length=length/2;
        temp=head;
        for(int i=1;i<length;i++){
            temp=temp.next;
         }
        temp.next=temp.next.next;
        return head;
    }

}