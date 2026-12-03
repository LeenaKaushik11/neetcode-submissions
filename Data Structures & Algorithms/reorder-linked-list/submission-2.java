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
        ListNode slow = head;
        ListNode fast = head.next; //need to get 2 in [1 2 3 4 5]
        while(fast!=null && fast.next!=null){
            slow= slow.next;
            fast= fast.next.next;
        }
        ListNode mid = slow;
        //System.out.println(mid.val);
        ListNode temp= mid.next;
        slow.next = null;
        ListNode prev = null;
        while(temp!=null){
            ListNode n = temp.next;
            temp.next= prev;
            prev = temp;
            temp = n;
        }
        //System.out.println(prev.val);
        ListNode head2 = prev;
        ListNode head1 = head;
        while(head2!=null){
            ListNode n1 = head1.next;
            ListNode n2 = head2.next;
            head1.next = head2;
            head2.next= n1;
            head1 = n1;
            head2 = n2; 
        }


        // while(head1!=null && head2!=null){
        // if(head1.val >= head2.val){
        //     dummy = head1;
        //     head1 = head1.next;
        //     dummy = dummy.next;
        // }else{
        //     dummy = head2;
        //     head2 = head2.next;
        //     dummy = dummy.next;
        // }
        // while(head1!=null){
        //     dummy= head1;
        //     dummy= dummy.next;
        //     head1= head1.next;
        // }
        // while(head2!=null){
        //     dummy= head2;
        //     dummy= dummy.next;
        //     head2 = head2.next;
        // }
        // head= res;
        //return res;
        // }
    }
}
