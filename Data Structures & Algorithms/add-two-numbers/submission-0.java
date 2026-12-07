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

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode res = new ListNode();
        ListNode dummy = res;
        int carry = 0;
        while(l1!=null || l2!=null || carry!=0){
            int n = l1 != null ? l1.val : 0;
            int m = l2 != null ? l2.val : 0;
            int val =n + m + carry;
            int v = val%10;
            res.next = new ListNode(v);
            carry = val/10;
            if(l1 != null) l1= l1.next;
            if(l2 != null) l2= l2.next;
            res= res.next;
        }
        return dummy.next;
    }
}
