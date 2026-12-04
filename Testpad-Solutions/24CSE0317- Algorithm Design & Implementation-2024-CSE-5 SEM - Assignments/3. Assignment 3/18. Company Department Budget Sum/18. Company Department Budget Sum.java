class Solution {
    public int totalBudget(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return root.val + totalBudget(root.left) + totalBudget(root.right);
    }
}