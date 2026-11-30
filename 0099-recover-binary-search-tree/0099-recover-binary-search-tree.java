
class Solution {

    TreeNode first = null;
    TreeNode second = null;
    TreeNode prev = null;

    public void recoverTree(TreeNode root) {
        inorder(root);

        // Swap the two incorrect node values
        int temp = first.val;
        first.val = second.val;
        second.val = temp;
    }

    private void inorder(TreeNode root) {

        if (root == null) {
            return;
        }

        // Visit left subtree
        inorder(root.left);

        // Find violations
        if (prev != null && prev.val > root.val) {

            // First violation
            if (first == null) {
                first = prev;
            }

            // Update second node
            second = root;
        }

        // Update previous node
        prev = root;

        // Visit right subtree
        inorder(root.right);
    }
}
