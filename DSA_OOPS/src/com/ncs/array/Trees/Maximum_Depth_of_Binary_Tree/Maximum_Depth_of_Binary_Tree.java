public class Maximum_Depth_of_Binary_Tree {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static int maxDepth(TreeNode root) {

        // Base case: empty tree
        if (root == null) {
            return 0;
        }

        // Find the depth of left subtree
        int leftDepth = maxDepth(root.left);

        // Find the depth of right subtree
        int rightDepth = maxDepth(root.right);

        // Return the maximum depth + current node
        return 1 + Math.max(leftDepth, rightDepth);
    }

    public static void main(String[] args) {

        // Create the binary tree
        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.right.left = new TreeNode(4);

        int result = maxDepth(root);

        System.out.println("Maximum Depth: " + result);
    }
}