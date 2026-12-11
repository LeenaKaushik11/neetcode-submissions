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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode res = new ListNode();
        res.next = head;
        ListNode dummy = res;

        ListNode curr = dummy;
        while (curr != null) {
            int count = 1;
            ListNode left = curr.next;
            curr = curr.next;

            while (count != k && curr != null) {
                count++;
                // System.out.println(curr.val+ " cou nt "+count);
                curr = curr.next;
            }
            if (curr == null)
                break;
            ListNode groupnext = curr.next;
            ListNode start = left;
            ListNode prev = groupnext;
            while (start != groupnext) {
                ListNode temp = start.next;
                start.next = prev;
                prev = start;
                start = temp;
            }
            dummy.next = prev;
            dummy = left;
            curr = left;
            // dummy update karna taaki jod pae
        }
        return res.next;
    }
}
