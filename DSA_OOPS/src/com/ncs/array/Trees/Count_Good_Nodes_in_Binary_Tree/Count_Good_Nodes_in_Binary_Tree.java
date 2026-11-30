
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
    int maxValue;

    NodeState(TreeNode node, int maxValue) {
        this.node = node;
        this.maxValue = maxValue;
    }
}

public class Count_Good_Nodes_in_Binary_Tree {

    public static int goodNodes(TreeNode root) {

        if (root == null) {
            return 0;
        }

        int count = 0;

        Stack<NodeState> stack = new Stack<>();

        // Start with root
        stack.push(new NodeState(root, root.val));

        while (!stack.isEmpty()) {

            NodeState state = stack.pop();

            TreeNode current = state.node;
            int maxValue = state.maxValue;

            // Check whether current node is good
            if (current.val >= maxValue) {
                count++;
            }

            // Update maximum value for children
            int newMax = Math.max(maxValue, current.val);

            // Add left child
            if (current.left != null) {
                stack.push(new NodeState(current.left, newMax));
            }

            // Add right child
            if (current.right != null) {
                stack.push(new NodeState(current.right, newMax));
            }
        }

        return count;
    }

    public static void main(String[] args) {

        // Construct binary tree
        TreeNode root = new TreeNode(2);

        root.left = new TreeNode(1);
        root.right = new TreeNode(1);

        root.left.left = new TreeNode(3);

        root.right.left = new TreeNode(1);
        root.right.right = new TreeNode(5);

        int result = goodNodes(root);

        System.out.println("Good Nodes: " + result);
    }
}
