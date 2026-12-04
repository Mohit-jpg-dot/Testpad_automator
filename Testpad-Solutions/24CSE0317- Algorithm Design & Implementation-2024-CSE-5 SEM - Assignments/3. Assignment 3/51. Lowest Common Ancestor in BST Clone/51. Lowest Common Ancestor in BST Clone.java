class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, int p, int q) {
        TreeNode curr = root;
        while (curr != null) {
            if (p < curr.val && q < curr.val) {
                curr = curr.left;
            } else if (p > curr.val && q > curr.val) {
                curr = curr.right;
            } else {
                return curr;
            }
        }
        return null;
    }
}