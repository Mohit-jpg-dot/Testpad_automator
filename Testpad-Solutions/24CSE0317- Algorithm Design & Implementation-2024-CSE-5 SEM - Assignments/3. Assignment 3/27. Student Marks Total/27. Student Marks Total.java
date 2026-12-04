class Solution {
    public int totalMarks(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return root.val + totalMarks(root.left) + totalMarks(root.right);
    }
}