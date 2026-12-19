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
    public int kthSmallest(TreeNode root, int k) {
        List<Integer> res= new ArrayList<>();
        find(root, res);
        return res.get(k-1);
    }

    void find(TreeNode node, List res){
        if(node == null) return ;
        find(node.left,res);
        res.add(node.val);
        find(node.right,res);
    }
}
