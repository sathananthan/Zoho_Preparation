public class Subtree_of_Another_Tree {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // Main function: check whether subRoot exists inside root
    public static boolean isSubtree(TreeNode root, TreeNode subRoot) {

        // An empty tree is considered a subtree
        if (subRoot == null) {
            return true;
        }

        // Main tree is empty, but subRoot is not
        if (root == null) {
            return false;
        }

        // Check whether the trees match at the current node
        if (isSameTree(root, subRoot)) {
            return true;
        }

        // Search in the left or right subtree
        return isSubtree(root.left, subRoot)
                || isSubtree(root.right, subRoot);
    }

    // Compare two trees exactly (Same Binary Tree)
    public static boolean isSameTree(TreeNode p, TreeNode q) {

        // Both nodes are empty
        if (p == null && q == null) {
            return true;
        }

        // Only one node is empty
        if (p == null || q == null) {
            return false;
        }

        // Node values are different
        if (p.val != q.val) {
            return false;
        }

        // Compare both left and right subtrees
        return isSameTree(p.left, q.left)
                && isSameTree(p.right, q.right);
    }

    public static void main(String[] args) {

        // Main tree
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        // Subtree
        TreeNode subRoot = new TreeNode(2);
        subRoot.left = new TreeNode(4);
        subRoot.right = new TreeNode(5);

        System.out.println("Example 1: " + isSubtree(root, subRoot));

        // Example 2
        TreeNode root2 = new TreeNode(1);
        root2.left = new TreeNode(2);
        root2.right = new TreeNode(3);
        root2.left.left = new TreeNode(4);
        root2.left.right = new TreeNode(5);
        root2.left.left.left = new TreeNode(6);

        TreeNode subRoot2 = new TreeNode(2);
        subRoot2.left = new TreeNode(4);
        subRoot2.right = new TreeNode(5);

        System.out.println("Example 2: " + isSubtree(root2, subRoot2));

        // Example 3: main tree itself matches
        TreeNode root3 = new TreeNode(7);
        root3.left = new TreeNode(8);

        TreeNode subRoot3 = new TreeNode(7);
        subRoot3.left = new TreeNode(8);

        System.out.println("Example 3: " + isSubtree(root3, subRoot3));
    }
}