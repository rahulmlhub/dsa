package day9;


public class PartitionList {
    public static void main(String[] args) {
        // Example test case
        ListNode head = new ListNode(1);
        head.next = new ListNode(4);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(2);
        head.next.next.next.next = new ListNode(5);
        head.next.next.next.next.next = new ListNode(2);

        int x = 3;

        ListNode newHead = partition(head, x);
        printList(newHead); // Expected Output: 1 -> 2 -> 2 -> 4 -> 3 -> 5
    }

    static ListNode partition(ListNode head, int x) {
        // Create two dummy nodes:
        // 'before' will store nodes < x
        // 'after' will store nodes >= x
        ListNode beforeHead = new ListNode(0);
        ListNode afterHead = new ListNode(0);

        // These pointers will be used to build the two lists
        ListNode before = beforeHead;
        ListNode after = afterHead;

        // Traverse the original list
        while (head != null) {
            if (head.val < x) {
                // Add the node to the 'before' list
                before.next = head;
                before = before.next;
            } else {
                // Add the node to the 'after' list
                after.next = head;
                after = after.next;
            }
            head = head.next;
        }

        // Important: End the 'after' list to avoid cycle
        after.next = null;

        // Connect the 'before' list to the 'after' list
        before.next = afterHead.next;

        // Return the head of the new partitioned list
        return beforeHead.next;
    }

    // Helper method to print list
    static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }
}

// Definition for singly linked list
//class ListNode {
//    int val;
//    ListNode next;
//    ListNode(int val) {
//        this.val = val;
//        this.next = null;
//    }
//}

