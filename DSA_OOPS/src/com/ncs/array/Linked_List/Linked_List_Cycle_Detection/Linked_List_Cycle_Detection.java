
public class Linked_List_Cycle_Detection {

    // Linked List Node
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }

    // Detect Cycle
    public static boolean hasCycle(ListNode head) {

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next;           // Move 1 step
            fast = fast.next.next;      // Move 2 steps

            if (slow == fast) {
                return true;
            }
        }

        return false;
    }

    // Create Linked List and optionally connect tail to a node
    public static ListNode createList(int[] arr, int index) {

        if (arr.length == 0) {
            return null;
        }

        ListNode head = new ListNode(arr[0]);
        ListNode curr = head;
        ListNode cycleNode = null;

        // Build the linked list
        for (int i = 1; i < arr.length; i++) {

            curr.next = new ListNode(arr[i]);
            curr = curr.next;

            if (i == index) {
                cycleNode = curr;
            }
        }

        // If index is 0, cycle starts at head
        if (index == 0) {
            cycleNode = head;
        }

        // Create cycle if index is valid
        if (index >= 0) {
            curr.next = cycleNode;
        }

        return head;
    }

    public static void main(String[] args) {

        // Example 1: Cycle exists
        int[] arr1 = {1, 2, 3, 4};

        // Tail connects to index 1 (node 2)
        ListNode head1 = createList(arr1, 1);

        System.out.println("Example 1: " + hasCycle(head1));


        // Example 2: No cycle
        int[] arr2 = {1, 2};

        // index = -1 means no cycle
        ListNode head2 = createList(arr2, -1);

        System.out.println("Example 2: " + hasCycle(head2));


        // Example 3: Empty linked list
        int[] arr3 = {};

        ListNode head3 = createList(arr3, -1);

        System.out.println("Example 3: " + hasCycle(head3));
    }
}
