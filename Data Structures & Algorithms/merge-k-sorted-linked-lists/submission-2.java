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
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> queue = new PriorityQueue<>((a,b) -> a.val - b.val);
        ListNode res = new ListNode();
        for(ListNode l: lists) {
            if(l==null) continue;
            queue.offer(l);
        }
        
        ListNode temp = res;
        while(!queue.isEmpty()){
            ListNode l = queue.poll();
            if(l.next!=null)
            queue.offer(l.next);
            temp.next = l;
            temp = temp.next;
        }
        return res.next;
    }
}
