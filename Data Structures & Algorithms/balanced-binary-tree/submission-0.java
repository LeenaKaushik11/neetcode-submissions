class Solution {
    public boolean isBalanced(TreeNode root) {
        if (root == null) return true;
        return isNodeBalanced(root) && isBalanced(root.left) && isBalanced(root.right);
    }

    boolean isNodeBalanced(TreeNode node) {
        return Math.abs(height(node.left) - height(node.right)) <= 1;
    }

    int height(TreeNode node) {
        if (node == null) return 0;
        return 1 + Math.max(height(node.left), height(node.right));
    }
}