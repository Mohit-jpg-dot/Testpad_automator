class Solution {
    public int countMembers(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return 1 + countMembers(root.left) + countMembers(root.right);
    }
}