public class Reverse_Nodes_in_K_Group {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public static ListNode reverseKGroup(ListNode head, int k) {

        // Dummy node before the head
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        // Points to the node before the current group
        ListNode groupPrev = dummy;

        while (true) {

            // Find the kth node of the current group
            ListNode kth = getKthNode(groupPrev, k);

            // Not enough nodes remaining
            if (kth == null) {
                break;
            }

            // Save the node after this group
            ListNode groupNext = kth.next;

            // Reverse the current group
            ListNode prev = groupNext;
            ListNode curr = groupPrev.next;

            while (curr != groupNext) {

                ListNode temp = curr.next;

                curr.next = prev;

                prev = curr;
                curr = temp;
            }

            // Connect previous group to the reversed group
            ListNode temp = groupPrev.next;
            groupPrev.next = kth;

            // Move groupPrev to the end of the reversed group
            groupPrev = temp;
        }

        return dummy.next;
    }

    // Find kth node from groupPrev
    private static ListNode getKthNode(ListNode groupPrev, int k) {

        ListNode curr = groupPrev;

        for (int i = 0; i < k; i++) {

            curr = curr.next;

            if (curr == null) {
                return null;
            }
        }

        return curr;
    }

    // Create linked list from array
    static ListNode createList(int[] arr) {

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        for (int value : arr) {
            tail.next = new ListNode(value);
            tail = tail.next;
        }

        return dummy.next;
    }

    // Print linked list
    static void printList(ListNode head) {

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

        ListNode head = createList(new int[]{1, 2, 3, 4, 5, 6});

        int k = 3;

        head = reverseKGroup(head, k);

        printList(head);
    }
}