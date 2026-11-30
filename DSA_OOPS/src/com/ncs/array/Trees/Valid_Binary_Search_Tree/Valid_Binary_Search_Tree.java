
import java.util.*;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}

class NodeState {
    TreeNode node;
    long min;
    long max;

    NodeState(TreeNode node, long min, long max) {
        this.node = node;
        this.min = min;
        this.max = max;
    }
}

public class Valid_Binary_Search_Tree {

    public static boolean isValidBST(TreeNode root) {

        if (root == null) {
            return true;
        }

        Stack<NodeState> stack = new Stack<>();

        // Initially, root has no restrictions
        stack.push(new NodeState(
            root,
            Long.MIN_VALUE,
            Long.MAX_VALUE
        ));

        while (!stack.isEmpty()) {

            NodeState state = stack.pop();

            TreeNode current = state.node;

            // Check whether current node is within valid range
            if (current.val <= state.min ||
                current.val >= state.max) {
                return false;
            }

            // Left subtree: values must be smaller
            if (current.left != null) {
                stack.push(new NodeState(
                    current.left,
                    state.min,
                    current.val
                ));
            }

            // Right subtree: values must be greater
            if (current.right != null) {
                stack.push(new NodeState(
                    current.right,
                    current.val,
                    state.max
                ));
            }
        }

        return true;
    }

    public static void main(String[] args) {

        // Example 1: Valid BST
        TreeNode root1 = new TreeNode(2);

        root1.left = new TreeNode(1);
        root1.right = new TreeNode(3);

        System.out.println(isValidBST(root1));

        // Example 2: Invalid BST
        TreeNode root2 = new TreeNode(1);

        root2.left = new TreeNode(2);
        root2.right = new TreeNode(3);

        System.out.println(isValidBST(root2));

        // Example 3: Invalid BST (ancestor violation)
        TreeNode root3 = new TreeNode(10);

        root3.left = new TreeNode(5);
        root3.right = new TreeNode(15);

        root3.right.left = new TreeNode(6);
        root3.right.right = new TreeNode(20);

        System.out.println(isValidBST(root3));
    }
}
