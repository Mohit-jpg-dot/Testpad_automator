class Solution {
    public int hasMealPlan(TreeNode root, int target) {
        if (root == null) {
            return 0;
        }
        if (root.left == null && root.right == null) {
            return root.val == target ? 1 : 0;
        }
        int rem = target - root.val;
        if (root.left != null && hasMealPlan(root.left, rem) == 1) {
            return 1;
        }
        if (root.right != null && hasMealPlan(root.right, rem) == 1) {
            return 1;
        }
        return 0;
    }
}