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
    public ListNode swapNodes(ListNode head, int k) {
        ListNode temp=head;
        ListNode temp1=head;
        ListNode temp2=head;
        int count=0;
        while(temp!=null){
            temp=temp.next;
            count++;
        }
        for(int i=1;i<k;i++){
            temp1=temp1.next;
        }
         for(int i=1;i<=count-k;i++){
            temp2=temp2.next;
        }
        int t=temp1.val;
        temp1.val=temp2.val;
        temp2.val=t;
        return head;
    }
}