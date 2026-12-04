class Solution {
    public int hasPathSum(TreeNode root, int target) {
        if (root == null) {
            return 0;
        }
        if (root.left == null && root.right == null) {
            return root.val == target ? 1 : 0;
        }
        int remaining = target - root.val;
        if (hasPathSum(root.left, remaining) == 1 || hasPathSum(root.right, remaining) == 1) {
            return 1;
        }
        return 0;
    }
}