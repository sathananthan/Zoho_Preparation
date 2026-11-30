public class Diameter_of_Binary_Tree {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // Stores the maximum diameter found
    static int diameter = 0;

    public static int diameterOfBinaryTree(TreeNode root) {

        diameter = 0;

        calculateHeight(root);

        return diameter;
    }

    public static int calculateHeight(TreeNode root) {

        // Base case
        if (root == null) {
            return 0;
        }

        // Find left subtree height
        int leftHeight = calculateHeight(root.left);

        // Find right subtree height
        int rightHeight = calculateHeight(root.right);

        // Calculate diameter passing through current node
        int currentDiameter = leftHeight + rightHeight;

        // Update maximum diameter
        diameter = Math.max(diameter, currentDiameter);

        // Return height of current subtree
        return 1 + Math.max(leftHeight, rightHeight);
    }

    public static void main(String[] args) {

        // Create binary tree
        TreeNode root = new TreeNode(1);

        root.right = new TreeNode(2);

        root.right.left = new TreeNode(3);
        root.right.right = new TreeNode(4);

        root.right.left.left = new TreeNode(5);

        System.out.println(
            "Diameter: " + diameterOfBinaryTree(root)
        );
    }
}