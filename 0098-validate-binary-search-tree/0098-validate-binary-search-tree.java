
class Solution {
    public boolean isValidBST(TreeNode root) {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean validate(TreeNode root, long min, long max) {

        if (root == null) {
            return true;
        }

        // Check whether current node violates the range
        if (root.val <= min || root.val >= max) {
            return false;
        }

        // Validate left and right subtrees
        return validate(root.left, min, root.val) &&
               validate(root.right, root.val, max);
    }
}
