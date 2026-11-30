public class Same_Binary_Tree {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static boolean isSameTree(TreeNode p, TreeNode q) {

        // Case 1: Both nodes are empty
        if (p == null && q == null) {
            return true;
        }

        // Case 2: Only one node is empty
        if (p == null || q == null) {
            return false;
        }

        // Case 3: Values are different
        if (p.val != q.val) {
            return false;
        }

        // Case 4: Compare left and right subtrees
        return isSameTree(p.left, q.left)
                && isSameTree(p.right, q.right);
    }

    public static void main(String[] args) {

        // Tree P
        TreeNode p = new TreeNode(1);
        p.left = new TreeNode(2);
        p.right = new TreeNode(3);

        // Tree Q
        TreeNode q = new TreeNode(1);
        q.left = new TreeNode(2);
        q.right = new TreeNode(3);

        System.out.println(isSameTree(p, q)); // true

        // Example 2: Different structure
        TreeNode p2 = new TreeNode(4);
        p2.left = new TreeNode(7);

        TreeNode q2 = new TreeNode(4);
        q2.right = new TreeNode(7);

        System.out.println(isSameTree(p2, q2)); // false

        // Example 3: Different values
        TreeNode p3 = new TreeNode(1);
        p3.left = new TreeNode(2);
        p3.right = new TreeNode(3);

        TreeNode q3 = new TreeNode(1);
        q3.left = new TreeNode(3);
        q3.right = new TreeNode(2);

        System.out.println(isSameTree(p3, q3)); // false

        // Example 4: Both empty
        System.out.println(isSameTree(null, null)); // true
    }
}