
public class Main {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    static int maxSum;

    public static int maxPathSum(TreeNode root) {
        maxSum = Integer.MIN_VALUE;

        maxGain(root);

        return maxSum;
    }

    private static int maxGain(TreeNode node) {

        // Base case
        if (node == null) {
            return 0;
        }

        // Find maximum gain from left and right subtrees
        int leftGain = maxGain(node.left);
        int rightGain = maxGain(node.right);

        // Ignore negative paths
        leftGain = Math.max(0, leftGain);
        rightGain = Math.max(0, rightGain);

        // Maximum path passing THROUGH this node
        int pathSum = node.val + leftGain + rightGain;

        // Update global answer
        maxSum = Math.max(maxSum, pathSum);

        // Return only ONE branch to parent
        return node.val + Math.max(leftGain, rightGain);
    }

    public static void main(String[] args) {

        // Example 1:
        //       1
        //      / \
        //     2   3

        TreeNode root1 = new TreeNode(1);
        root1.left = new TreeNode(2);
        root1.right = new TreeNode(3);

        System.out.println("Example 1: " + maxPathSum(root1)); // 6


        // Example 2:
        //       -15
        //       /  \
        //     10    20
        //          /  \
        //         15   5
        //        /
        //      -5

        TreeNode root2 = new TreeNode(-15);
        root2.left = new TreeNode(10);
        root2.right = new TreeNode(20);
        root2.right.left = new TreeNode(15);
        root2.right.right = new TreeNode(5);
        root2.right.left.left = new TreeNode(-5);

        System.out.println("Example 2: " + maxPathSum(root2)); // 40


        // Example 3: All negative values

        TreeNode root3 = new TreeNode(-2);
        root3.left = new TreeNode(-1);
        root3.right = new TreeNode(-3);

        System.out.println("Example 3: " + maxPathSum(root3)); // -1
    }
}
