
import java.util.*;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}

public class Count_Good_Nodes_in_Binary_Tree1 {

    public static int goodNodes(TreeNode root) {
    return dfs(root, Integer.MIN_VALUE);
}

public static int dfs(TreeNode root, int maxValue) {

    if (root == null) {
        return 0;
    }

    int count = 0;

    if (root.val >= maxValue) {
        count = 1;
    }

    int newMax = Math.max(maxValue, root.val);

    count += dfs(root.left, newMax);
    count += dfs(root.right, newMax);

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
