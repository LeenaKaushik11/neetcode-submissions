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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null && list2 == null)
            return list1;
        if (list1 == null)
            return list2;
        if (list2 == null)
            return list1;
            ListNode res = new ListNode();
        ListNode dummy = res;
        ListNode c1 = list1, c2 = list2;

        while (c1 != null && c2 != null) {
            // System.out.println(c1.val +" c1 "+ c2.val+" c2");
            if (c1.val > c2.val) {
                // System.out.println("herev c2");
                dummy.next = c2;
                c2 = c2.next;
            } else {
                // System.out.println("herev c1");
                dummy.next = c1;
                c1= c1.next;
            }
            dummy= dummy.next;
        }

        while(c1!=null){
            //System.out.println(c1.val +" c1 heheh ");
            dummy.next= c1;
            c1= c1.next;
            dummy= dummy.next;
        }
        while(c2!=null){
            //System.out.println(c2.val+" bshbce c2");
            dummy.next= c2;
            c2= c2.next;
            dummy= dummy.next;
        }
        return res.next;
    }
}