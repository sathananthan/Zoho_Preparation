
import java.util.*;

public class Copy_Linked_List_with_Random_Pointer {

    static class Node {
        int val;
        Node next;
        Node random;

        Node(int val) {
            this.val = val;
        }
    }

    public static Node copyRandomList(Node head) {

        if (head == null) {
            return null;
        }

        // Step 1: Create a HashMap
        // Original node -> Copied node
        HashMap<Node, Node> map = new HashMap<>();

        // Pass 1: Create all copied nodes
        Node curr = head;

        while (curr != null) {
            map.put(curr, new Node(curr.val));
            curr = curr.next;
        }
        
/*  for (Map.Entry<Node, Node> entry : map.entrySet()) {
        System.out.println(
            "Original: " + entry.getKey().val +
            " → Copy: " + entry.getValue().val
        );
    } 
*/
        // Pass 2: Connect next and random pointers
        curr = head;

        while (curr != null) {

            Node copy = map.get(curr);

            // Connect copied next pointer
            copy.next = map.get(curr.next);

            // Connect copied random pointer
            copy.random = map.get(curr.random);

            curr = curr.next;
        }

        // Return copied head
        return map.get(head);
    }

    // Build original list using values and random indexes
    public static Node createList(int[][] arr) {

        if (arr.length == 0) return null;

        Node[] nodes = new Node[arr.length];

        // Create all nodes
        for (int i = 0; i < arr.length; i++) {
            nodes[i] = new Node(arr[i][0]);
        }

        // Connect next and random pointers
        for (int i = 0; i < arr.length; i++) {

            // Connect next
            if (i < arr.length - 1) {
                nodes[i].next = nodes[i + 1];
            }

            // Connect random using index
            int randomIndex = arr[i][1];

            if (randomIndex != -1) {
                nodes[i].random = nodes[randomIndex];
            }
        }

        return nodes[0];
    }

    // Print list in [value, randomIndex] format
    public static void printList(Node head) {

        HashMap<Node, Integer> indexMap = new HashMap<>();

        Node curr = head;
        int index = 0;

        // Store each node's index
        while (curr != null) {
            indexMap.put(curr, index++);
            curr = curr.next;
        }

        curr = head;

        System.out.print("[");

        while (curr != null) {

            System.out.print("[" + curr.val + ",");

            if (curr.random == null) {
                System.out.print("null");
            } else {
                System.out.print(indexMap.get(curr.random));
            }

            System.out.print("]");

            if (curr.next != null) {
                System.out.print(",");
            }

            curr = curr.next;
        }

        System.out.println("]");
    }

    public static void main(String[] args) {

        // Each row: {node value, random index}
        // -1 means random = null
        int[][] arr = {
            {3, -1},
            {7, 3},
            {4, 0},
            {5, 1}
        };

        // Create original list
        Node head = createList(arr);

        System.out.println("Original List:");
        printList(head);

        // Deep copy
        Node copiedHead = copyRandomList(head);

        System.out.println("Copied List:");
        printList(copiedHead);
    }
}
