package day8;

/*
 * Remove Nth Node From End of List
 * Problem: Given the head of a linked list, remove the nth node from the end.
 */

public class RemoveNthNodeFromEnd {

    // Definition for singly-linked list node
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) {
            this.val = val;
        }
    }

    /**
     * Removes the nth node from the end of the list.
     */
    public static ListNode removeNthFromEnd(ListNode head, int n) {
        // 🟩 Step 1: Create dummy node before head to handle edge cases
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        // Two pointers: fast and slow
        ListNode fast = dummy;
        ListNode slow = dummy;

        // 🟨 Step 2: Move 'fast' n steps ahead
        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }

        // 🟦 Step 3: Move both 'fast' and 'slow' until fast reaches the end
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }

        // 🟧 Step 4: Remove nth node (slow.next is the target)
        slow.next = slow.next.next;

        // 🟪 Step 5: Return new head (dummy.next)
        return dummy.next;
    }

    // Utility function to print a linked list
    public static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }

    // 🧪 Example usage
    public static void main(String[] args) {
        // Create list: 1 -> 2 -> 3 -> 4 -> 5
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        System.out.print("Original List: ");
        printList(head);

        int n = 2;
        head = removeNthFromEnd(head, n);

        System.out.print("After Removing " + n + "th Node From End: ");
        printList(head);
    }
}

