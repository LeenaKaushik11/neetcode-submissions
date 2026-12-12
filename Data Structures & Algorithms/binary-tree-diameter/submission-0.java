class Solution {
    // Yeh global variable ab tak ka sabse bada diameter store karega
    int maxDiameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return maxDiameter;
    }

    // Yeh helper method sirf node ki HEIGHT return karega
    private int height(TreeNode node) {
        // Base case: agar node null hai toh height 0
        if (node == null) {
            return 0;
        }

        // 1. Left aur Right subtree ki height mangwao
        int leftHeight = height(node.left);
        int rightHeight = height(node.right);

        // 2. Is node par banne wala diameter check karo aur max update karo
        maxDiameter = Math.max(maxDiameter, leftHeight + rightHeight);

        // 3. Parent ko sirf ek hi lambi branch (height) wapas bhejo
        return 1 + Math.max(leftHeight, rightHeight);


        
    }
}