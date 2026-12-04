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
        ListNode temp = head;
        while(n!=0) {
            temp = temp.next;
            n--;
        }
        ListNode temp2 = new ListNode(0, head);
        if(temp==null) {
            head = head.next;
        } else {
        while(temp != null){
            temp=temp.next;
            temp2= temp2.next;
        }
        temp2.next = temp2.next.next;
        }
        return head;
    }
}
