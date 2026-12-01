
import java.util.*;

public class Serialize_and_Deserialize_Binary_Tree {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    static class Codec {

        // SERIALIZATION
        public String serialize(TreeNode root) {

            StringBuilder result = new StringBuilder();

            preorder(root, result);

            return result.toString();
        }

        private void preorder(TreeNode node, StringBuilder result) {

            if (node == null) {
                result.append("null,");
                return;
            }

            // Save root
            result.append(node.val).append(",");

            // Save left subtree
            preorder(node.left, result);

            // Save right subtree
            preorder(node.right, result);
        }

        // DESERIALIZATION
        public TreeNode deserialize(String data) {

            String[] values = data.split(",");

            int[] index = {0};

            return buildTree(values, index);
        }

        private TreeNode buildTree(String[] values, int[] index) {

            String value = values[index[0]];
            index[0]++;

            if (value.equals("null")) {
                return null;
            }

            TreeNode root = new TreeNode(Integer.parseInt(value));

            root.left = buildTree(values, index);

            root.right = buildTree(values, index);

            return root;
        }
    }

    // Helper to create a tree from level-order input
    public static TreeNode createTree(Integer[] arr) {

        if (arr.length == 0 || arr[0] == null) {
            return null;
        }

        TreeNode root = new TreeNode(arr[0]);

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int i = 1;

        while (!queue.isEmpty() && i < arr.length) {

            TreeNode curr = queue.poll();

            if (i < arr.length && arr[i] != null) {
                curr.left = new TreeNode(arr[i]);
                queue.offer(curr.left);
            }
            i++;

            if (i < arr.length && arr[i] != null) {
                curr.right = new TreeNode(arr[i]);
                queue.offer(curr.right);
            }
            i++;
        }

        return root;
    }

    // Print reconstructed tree in level order
    public static void printTree(TreeNode root) {

        if (root == null) {
            System.out.println("[]");
            return;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        List<String> result = new ArrayList<>();

        queue.offer(root);

        while (!queue.isEmpty()) {

            TreeNode curr = queue.poll();

            if (curr == null) {
                result.add("null");
                continue;
            }

            result.add(String.valueOf(curr.val));

            queue.offer(curr.left);
            queue.offer(curr.right);
        }

        while (!result.isEmpty()
                && result.get(result.size() - 1).equals("null")) {
            result.remove(result.size() - 1);
        }

        System.out.println(result);
    }

    public static void main(String[] args) {

        Integer[] input = {1, 2, 3, null, null, 4, 5};

        TreeNode root = createTree(input);

        Codec codec = new Codec();

        // Serialize
        String data = codec.serialize(root);

        System.out.println("Serialized:");
        System.out.println(data);

        // Deserialize
        TreeNode newRoot = codec.deserialize(data);

        System.out.println("\nDeserialized:");
        printTree(newRoot);

        // Empty tree test
        TreeNode emptyRoot = null;

        String emptyData = codec.serialize(emptyRoot);

        System.out.println("\nEmpty tree:");
        System.out.println(emptyData);

        printTree(codec.deserialize(emptyData));
    }
}
