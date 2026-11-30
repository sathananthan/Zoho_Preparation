public class Invert_Binary_Tree {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static TreeNode invertTree(TreeNode root) {

        // Base case: empty tree
        if (root == null) {
            return null;
        }

        // Step 1: Swap left and right children
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;

        // Step 2: Invert left subtree
        invertTree(root.left);

        // Step 3: Invert right subtree
        invertTree(root.right);

        return root;
    }

    // Build tree for testing
    static TreeNode createTree() {

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);

        return root;
    }

    // Print tree using level-order traversal
    static void printTree(TreeNode root) {

        if (root == null) {
            System.out.println("[]");
            return;
        }

        java.util.Queue<TreeNode> queue =
                new java.util.LinkedList<>();

        queue.add(root);

        while (!queue.isEmpty()) {

            TreeNode current = queue.poll();

            System.out.print(current.val + " ");

            if (current.left != null) {
                queue.add(current.left);
            }

            if (current.right != null) {
                queue.add(current.right);
            }
        }

        System.out.println();
    }

    public static void main(String[] args) {

        TreeNode root = createTree();

        System.out.println("Before Inverting:");
        printTree(root);

        root = invertTree(root);

        System.out.println("After Inverting:");
        printTree(root);
    }
}