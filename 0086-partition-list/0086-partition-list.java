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
    public ListNode partition(ListNode head, int x) {
        ListNode dummy1=new ListNode(0);
        ListNode dummy2=new ListNode(0);
        ListNode small=dummy2;
        ListNode large=dummy1;
        ListNode temp=head;
        while(temp!=null){
              if(temp.val>=x){
                large.next=temp;
                large=large.next;
              }
              else{ 
                    small.next=temp;
                    small=small.next;
              }
              temp=temp.next;
        }                    
        small.next=dummy1.next;
        large.next = null;
     return dummy2.next;
        
    }
}