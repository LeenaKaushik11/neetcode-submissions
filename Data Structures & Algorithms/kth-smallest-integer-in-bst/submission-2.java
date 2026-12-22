/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    int count = 0;
    int res = 0;
    public int kthSmallest(TreeNode root, int k) {
       // List<Integer> res= new ArrayList<>();
       count =k;
       find(root);
        return res;
        //return ;
    }

    void find(TreeNode node){
        if(node == null) return ;
        find(node.left);
        if(count == 0) return;
        count--;
        //res.add(node.val);
        if(count==0) {
            res = node.val;
            return;
        }
        find(node.right);
    }
}
