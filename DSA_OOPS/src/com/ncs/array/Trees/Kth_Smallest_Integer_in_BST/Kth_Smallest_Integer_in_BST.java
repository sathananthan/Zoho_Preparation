
import java.util.Stack;

public class Kth_Smallest_Integer_in_BST {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static int kthSmallest(TreeNode root, int k) {

        Stack<TreeNode> stack = new Stack<>();
        TreeNode curr = root;

        while (curr != null || !stack.isEmpty()) {

            // 1. Go as far left as possible
            while (curr != null) {
                stack.push(curr);
                curr = curr.left;
            }

            // 2. Visit the smallest unvisited node
            curr = stack.pop();

            // 3. Count this node
            k--;

            // 4. If k becomes 0, we found the answer
            if (k == 0) {
                return curr.val;
            }

            // 5. Explore the right subtree
            curr = curr.right;
        }

        return -1;
    }

    public static void main(String[] args) {

        // BST:
        //       4
        //      / \
        //     3   5
        //    /
        //   2

        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(3);
        root.right = new TreeNode(5);
        root.left.left = new TreeNode(2);

        int k = 4;

        int result = kthSmallest(root, k);

        System.out.println("Kth Smallest Value: " + result);
    }
}
