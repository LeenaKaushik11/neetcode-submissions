class Solution {
    public boolean isBalanced(TreeNode root) {
        return checkHeight(root) != -1;
    }

    private int checkHeight(TreeNode node) {
        if (node == null) return 0;

        int left = checkHeight(node.left);
        if (left == -1) return -1; // Left subtree already unbalanced

        int right = checkHeight(node.right);
        if (right == -1) return -1; // Right subtree already unbalanced

        if (Math.abs(left - right) > 1) return -1; // Current node unbalanced

        return 1 + Math.max(left, right); // Return actual height
    }
}