class Solution {
    public int[] findMinMax(TreeNode root) {
        if (root == null) return new int[]{};
        TreeNode currMin = root;
        while (currMin.left != null) {
            currMin = currMin.left;
        }
        TreeNode currMax = root;
        while (currMax.right != null) {
            currMax = currMax.right;
        }
        return new int[]{currMin.val, currMax.val};
    }
}