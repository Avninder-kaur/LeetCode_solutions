class Solution {

    TreeNode prev = null;
    TreeNode first = null;
    TreeNode middle = null;
    TreeNode last = null;

    public void recoverTree(TreeNode root) {

        inorder(root);

        // Swap incorrect nodes
        if (last != null) {
            int temp = first.val;
            first.val = last.val;
            last.val = temp;
        } 
        else {
            int temp = first.val;
            first.val = middle.val;
            middle.val = temp;
        }
    }

    public void inorder(TreeNode root) {

        // Base condition
        if (root == null) return;

        // Left
        inorder(root.left);

        // Compare previous and current node
        if (prev != null && prev.val > root.val) {

            if (first == null) {
                first = prev;
                middle = root;
            } 
            else {
                last = root;
            }
        }

        // Update previous node
        prev = root;

        // Right
        inorder(root.right);
    }
}