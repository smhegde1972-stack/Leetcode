/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode temp1=headA;
        ListNode temp2=headB;
       int length1=0;
       int length2=0;
       int length;
        while(temp1!=null){
            temp1=temp1.next;
            length1++;
        }
         while(temp2!=null){
            temp2=temp2.next;
            length2++;
        }
        if(length1>length2)  length=length1-length2;
        else length=length2-length1;
        temp1=headA;
        temp2=headB;
        if(length1>length2){
            for(int i=0;i<length;i++){
                temp1=temp1.next;
            }
        }
            else {
                for(int i=0;i<length;i++){
                temp2=temp2.next;
            }
            }
        
            while(temp1!=null && temp2!=null){
                if(temp1==temp2){
                    return temp1;
                }
                else{
                    temp1=temp1.next;
                    temp2=temp2.next;
                }
            }
            return null;        
    }
}