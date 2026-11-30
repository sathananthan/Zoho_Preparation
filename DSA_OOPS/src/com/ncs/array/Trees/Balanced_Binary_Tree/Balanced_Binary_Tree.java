public class Balanced_Binary_Tree {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static boolean isBalanced(TreeNode root) {
        return height(root) != -1;
    }

    private static int height(TreeNode root) {

        // Base case
        if (root == null) {
            return 0;
        }

        // Find left subtree height
        int leftHeight = height(root.left);

        // If left subtree is unbalanced, stop
        if (leftHeight == -1) {
            return -1;
        }

        // Find right subtree height
        int rightHeight = height(root.right);

        // If right subtree is unbalanced, stop
        if (rightHeight == -1) {
            return -1;
        }

        // Check height difference
        if (Math.abs(leftHeight - rightHeight) > 1) {
            return -1;
        }

        // Return height if balanced
        return 1 + Math.max(leftHeight, rightHeight);
    }

    public static void main(String[] args) {

        // Example 1
        TreeNode root1 = new TreeNode(1);
        root1.left = new TreeNode(2);
        root1.right = new TreeNode(3);
        root1.right.left = new TreeNode(4);

        System.out.println("Example 1: " + isBalanced(root1));

        // Example 2
        TreeNode root2 = new TreeNode(1);
        root2.left = new TreeNode(2);
        root2.right = new TreeNode(3);
        root2.right.left = new TreeNode(4);
        root2.right.left.left = new TreeNode(5);

        System.out.println("Example 2: " + isBalanced(root2));

        // Example 3
        TreeNode root3 = null;

        System.out.println("Example 3: " + isBalanced(root3));
    }
}