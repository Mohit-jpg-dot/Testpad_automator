class Solution {
    public int orgDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int leftDepth = orgDepth(root.left);
        int rightDepth = orgDepth(root.right);
        return Math.max(leftDepth, rightDepth) + 1;
    }
}