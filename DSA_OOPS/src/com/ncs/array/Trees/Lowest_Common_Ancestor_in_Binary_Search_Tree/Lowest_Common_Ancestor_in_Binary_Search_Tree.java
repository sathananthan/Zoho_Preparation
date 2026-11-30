
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}

public class Lowest_Common_Ancestor_in_Binary_Search_Tree {

    public static TreeNode lowestCommonAncestor(
            TreeNode root, TreeNode p, TreeNode q) {

        // Both nodes are in the left subtree
        if (p.val < root.val && q.val < root.val) {
            return lowestCommonAncestor(root.left, p, q);
        }

        // Both nodes are in the right subtree
        if (p.val > root.val && q.val > root.val) {
            return lowestCommonAncestor(root.right, p, q);
        }

        // Split point: current node is the LCA
        return root;
    }

    public static void main(String[] args) {

        // Construct BST
        TreeNode root = new TreeNode(5);

        root.left = new TreeNode(3);
        root.right = new TreeNode(8);

        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(4);

        root.right.left = new TreeNode(7);
        root.right.right = new TreeNode(9);

        root.left.left.right = new TreeNode(2);

        // Example 1
        TreeNode p1 = root.left;
        TreeNode q1 = root.right;

        TreeNode result1 = lowestCommonAncestor(root, p1, q1);
        System.out.println("LCA of 3 and 8: " + result1.val);

        // Example 2
        TreeNode p2 = root.left;
        TreeNode q2 = root.left.right;

        TreeNode result2 = lowestCommonAncestor(root, p2, q2);
        System.out.println("LCA of 3 and 4: " + result2.val);
    }
}
