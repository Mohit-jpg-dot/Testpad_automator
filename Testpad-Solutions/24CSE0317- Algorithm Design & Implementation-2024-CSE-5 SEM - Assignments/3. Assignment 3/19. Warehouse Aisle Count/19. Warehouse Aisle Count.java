class Solution {
    public int countAisles(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return 1 + countAisles(root.left) + countAisles(root.right);
    }
}