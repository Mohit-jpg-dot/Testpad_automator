class Solution {
    public int hasSafePath(TreeNode root, int threshold) {
        if (root == null) {
            return 0;
        }
        if (root.left == null && root.right == null) {
            return root.val == threshold ? 1 : 0;
        }
        int remaining = threshold - root.val;
        if (hasSafePath(root.left, remaining) == 1 || hasSafePath(root.right, remaining) == 1) {
            return 1;
        }
        return 0;
    }
}