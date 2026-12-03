class Solution {
    public boolean findTarget(TreeNode root, int k) {
        HashSet<Integer> set = new HashSet<>();
        return target(root, k, set);
    }

    public boolean target(TreeNode root, int k, HashSet<Integer> set) {

        if (root == null) return false;

        if (set.contains(k - root.val)) {
            return true;
        }

        set.add(root.val);

        return target(root.left, k, set) ||
               target(root.right, k, set);
    }
}