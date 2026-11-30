public class Remove_Nth_Node_From_End_of_List {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public static ListNode removeNthFromEnd(ListNode head, int n) {

        // Step 1: Create dummy node
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        // Step 2: Initialize two pointers
        ListNode slow = dummy;
        ListNode fast = dummy;

        // Step 3: Move fast forward by n nodes
        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }

        // Step 4: Move both pointers together
        while (fast.next != null) {
            slow = slow.next;
            fast = fast.next;
        }

        // Step 5: Remove the target node
        slow.next = slow.next.next;

        // Step 6: Return the actual head
        return dummy.next;
    }

    // Create linked list from array
    public static ListNode createList(int[] arr) {

        if (arr.length == 0) return null;

        ListNode head = new ListNode(arr[0]);
        ListNode curr = head;

        for (int i = 1; i < arr.length; i++) {
            curr.next = new ListNode(arr[i]);
            curr = curr.next;
        }

        return head;
    }

    // Print linked list
    public static void printList(ListNode head) {

        while (head != null) {
            System.out.print(head.val);

            if (head.next != null) {
                System.out.print(" -> ");
            }

            head = head.next;
        }

        System.out.println(" -> null");
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4};
        int n = 3;

        ListNode head = createList(arr);

        System.out.println("Original List:");
        printList(head);

        head = removeNthFromEnd(head, n);

        System.out.println("After Removing " + n + "th Node From End:");
        printList(head);

        int[] arr1 = {1,2};
        int n1 = 2;

        ListNode head1 = createList(arr1);

        System.out.println("Original List:");
        printList(head1);

        head = removeNthFromEnd(head1, n1);

        System.out.println("After Removing " + n + "th Node From End:");
        printList(head1);
    }
}