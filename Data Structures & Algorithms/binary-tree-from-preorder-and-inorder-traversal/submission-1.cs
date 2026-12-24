public class Solution {
    Dictionary<int, int> store = new();
    public TreeNode BuildTree(int[] preorder, int[] inorder) {
        for (int i = 0; i < inorder.Length; i++) 
            store.Add(inorder[i], i);

        return Build(preorder, 0, preorder.Length - 1, inorder, 0, inorder.Length - 1);
    }

    TreeNode Build(int[] preorder, int preStart, int preEnd, int[] inorder, int inStart,
                   int inEnd) {
        if (preStart > preEnd || inStart > inEnd)
            return null;

        TreeNode root = new TreeNode(preorder[preStart]);
        int rootIndexInorder = store[root.val];
        int numsLeft = rootIndexInorder - inStart;

        root.left = Build(preorder, preStart + 1, preStart + numsLeft, inorder, inStart,
                          rootIndexInorder - 1);
        root.right =
            Build(preorder, preStart + numsLeft + 1, preEnd, inorder, rootIndexInorder + 1, inEnd);

        return root;
    }
}
