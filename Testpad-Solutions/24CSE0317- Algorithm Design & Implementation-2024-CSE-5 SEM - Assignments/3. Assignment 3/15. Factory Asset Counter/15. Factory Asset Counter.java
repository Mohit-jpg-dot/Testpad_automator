class Solution {
    public int countAssets(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return 1 + countAssets(root.left) + countAssets(root.right);
    }
}