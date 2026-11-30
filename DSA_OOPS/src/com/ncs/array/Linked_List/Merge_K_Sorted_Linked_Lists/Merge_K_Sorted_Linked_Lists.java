import java.util.PriorityQueue;

public class Merge_K_Sorted_Linked_Lists {

    static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    public static Node mergeKLists(Node[] lists) {

        // Min Heap
        PriorityQueue<Node> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.val, b.val)
        );

        // Add first node of every non-empty list
        for (Node node : lists) {
            if (node != null) {
                pq.offer(node);
            }
        }

        // Dummy node
        Node dummy = new Node(-1);
        Node tail = dummy;

        // Process until heap becomes empty
        while (!pq.isEmpty()) {

            // Get smallest node
            Node node = pq.poll();      //remove and return highest priority level

            // Save next node before changing links
            Node next = node.next;

            // Append to result
            tail.next = node;
            tail = node;

            // Add next node from the same list
            if (next != null) {
                pq.offer(next);
            }
        }

        // Ensure the merged list ends properly
        tail.next = null;

        return dummy.next;
    }

    // Create a linked list from an array
    static Node createList(int[] arr) {

        Node dummy = new Node(-1);
        Node tail = dummy;

        for (int value : arr) {
            tail.next = new Node(value);
            tail = tail.next;
        }

        return dummy.next;
    }

    // Print linked list
    static void printList(Node head) {

        while (head != null) {
            System.out.print(head.val);

            if (head.next != null) {
                System.out.print(" -> ");
            }

            head = head.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Node[] lists = {
            createList(new int[]{1, 2, 4}),
            createList(new int[]{1, 3, 5}),
            createList(new int[]{3, 6})
        };

        Node result = mergeKLists(lists);

        printList(result);
    }
}