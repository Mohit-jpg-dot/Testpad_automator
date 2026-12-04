class Solution {
    public int deepestFolderLevel(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int leftDepth = deepestFolderLevel(root.left);
        int rightDepth = deepestFolderLevel(root.right);
        return Math.max(leftDepth, rightDepth) + 1;
    }
}