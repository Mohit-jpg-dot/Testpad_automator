class Solution {
    public int supplyChainLength(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int leftHeight = supplyChainLength(root.left);
        int rightHeight = supplyChainLength(root.right);
        return Math.max(leftHeight, rightHeight) + 1;
    }
}