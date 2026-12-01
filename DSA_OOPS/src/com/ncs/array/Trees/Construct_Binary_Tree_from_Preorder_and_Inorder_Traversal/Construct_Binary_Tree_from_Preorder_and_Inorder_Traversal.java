
import java.util.HashMap;

public class Construct_Binary_Tree_from_Preorder_and_Inorder_Traversal {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    static int preIndex;
    static HashMap<Integer, Integer> inorderMap;

    public static TreeNode buildTree(int[] preorder, int[] inorder) {

        preIndex = 0;
        inorderMap = new HashMap<>();

        // Store value -> index in inorder
        for (int i = 0; i < inorder.length; i++) {
            inorderMap.put(inorder[i], i);
        }

        return build(preorder, 0, inorder.length - 1);
    }

    private static TreeNode build(int[] preorder, int left, int right) {

        // No nodes in this subtree
        if (left > right) {
            return null;
        }

        // Preorder gives us the root
        int rootValue = preorder[preIndex];
        preIndex++;

        TreeNode root = new TreeNode(rootValue);

        // Find root position in inorder
        int rootIndex = inorderMap.get(rootValue);

        // Build left subtree
        root.left = build(preorder, left, rootIndex - 1);

        // Build right subtree
        root.right = build(preorder, rootIndex + 1, right);

        return root;
    }

    // Print tree in preorder to verify construction
    public static void printPreorder(TreeNode root) {
        if (root == null) {
            System.out.print("null ");
            return;
        }

        System.out.print(root.val + " ");
        printPreorder(root.left);
        printPreorder(root.right);
    }

    public static void main(String[] args) {

        int[] preorder = {1, 2, 3, 4};
        int[] inorder  = {2, 1, 3, 4};

        TreeNode root = buildTree(preorder, inorder);

        System.out.println("Constructed Tree - Preorder:");
        printPreorder(root);
    }
}
