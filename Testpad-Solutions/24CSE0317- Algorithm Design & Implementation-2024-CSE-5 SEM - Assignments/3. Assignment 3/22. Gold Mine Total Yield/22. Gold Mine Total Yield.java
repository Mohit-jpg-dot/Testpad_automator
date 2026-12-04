class Solution {
    public int totalGold(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return root.val + totalGold(root.left) + totalGold(root.right);
    }
}