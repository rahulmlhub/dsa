package day8;

/*
 * Remove Duplicates from Sorted List II
 * Problem: Delete all nodes that have duplicate numbers,
 *          leaving only distinct numbers from the original list.
 */

public class RemoveDuplicatesFromSortedList2 {

    // Definition for singly-linked list node
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) {
            this.val = val;
        }
    }

    /**
     * Removes all duplicates so that only distinct numbers remain.
     */
    public static ListNode deleteDuplicates(ListNode head) {
        if (head == null) return null;

        // 🟩 Step 1: Create dummy node for handling edge cases
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        // 'prev' points to the last node before duplicates
        ListNode prev = dummy;

        // 'curr' traverses the list
        ListNode curr = head;

        while (curr != null) {

            // 🟨 Step 2: Detect duplicates
            boolean isDuplicate = false;
            while (curr.next != null && curr.val == curr.next.val) {
                isDuplicate = true;
                curr = curr.next;  // skip duplicate nodes
            }

            // 🟦 Step 3: If duplicates were found, skip them entirely
            if (isDuplicate) {
                prev.next = curr.next; // remove all duplicates
            } else {
                prev = prev.next; // no duplicate, move prev forward
            }

            curr = curr.next; // always move curr forward
        }

        // 🟧 Step 4: Return new list head
        return dummy.next;
    }

    // Utility function to print linked list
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
        // Example 1: 1 -> 2 -> 3 -> 3 -> 4 -> 4 -> 5
        ListNode head1 = new ListNode(1);
        head1.next = new ListNode(2);
        head1.next.next = new ListNode(3);
        head1.next.next.next = new ListNode(3);
        head1.next.next.next.next = new ListNode(4);
        head1.next.next.next.next.next = new ListNode(4);
        head1.next.next.next.next.next.next = new ListNode(5);

        System.out.print("Original List: ");
        printList(head1);

        ListNode result1 = deleteDuplicates(head1);
        System.out.print("After Removing Duplicates: ");
        printList(result1);

        // Example 2: 1 -> 1 -> 1 -> 2 -> 3
        ListNode head2 = new ListNode(1);
        head2.next = new ListNode(1);
        head2.next.next = new ListNode(1);
        head2.next.next.next = new ListNode(2);
        head2.next.next.next.next = new ListNode(3);

        System.out.print("\nOriginal List: ");
        printList(head2);

        ListNode result2 = deleteDuplicates(head2);
        System.out.print("After Removing Duplicates: ");
        printList(result2);
    }
}

