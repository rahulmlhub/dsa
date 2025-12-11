package day8;

/*
 * MergeTwoSortedLists.java
 *
 * Problem: Merge two sorted linked lists into one sorted list.
 * Both lists are sorted in ascending order.
 *
 * Example:
 *  list1 = 1 -> 2 -> 4
 *  list2 = 1 -> 3 -> 4
 *  Output = 1 -> 1 -> 2 -> 3 -> 4 -> 4
 */

public class MergeTwoSortedLists {

    // Definition for singly-linked list node
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) {
            this.val = val;
        }
    }

    /**
     * Merges two sorted linked lists into one sorted list.
     *
     * @param list1 Head of first sorted list
     * @param list2 Head of second sorted list
     * @return Head of the merged sorted list
     */
    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        // Dummy node to simplify edge cases (empty lists, etc.)
        ListNode dummy = new ListNode(-1);
        ListNode curr = dummy; // pointer to build the result list

        // Traverse both lists until one becomes null
        while (list1 != null && list2 != null) {

            // Compare current nodes from both lists
            if (list1.val <= list2.val) {
                curr.next = list1;     // attach smaller node
                list1 = list1.next;    // move pointer ahead in list1
            } else {
                curr.next = list2;     // attach smaller node
                list2 = list2.next;    // move pointer ahead in list2
            }

            curr = curr.next;          // move result pointer
        }

        // Attach the remaining part of whichever list is not empty
        if (list1 != null) curr.next = list1;
        else curr.next = list2;

        // Return merged list starting from dummy.next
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

        // Create first sorted list: 1 -> 2 -> 4
        ListNode l1 = new ListNode(1);
        l1.next = new ListNode(2);
        l1.next.next = new ListNode(4);

        // Create second sorted list: 1 -> 3 -> 4
        ListNode l2 = new ListNode(1);
        l2.next = new ListNode(3);
        l2.next.next = new ListNode(4);

        System.out.print("List 1: ");
        printList(l1);
        System.out.print("List 2: ");
        printList(l2);

        // Merge both lists
        ListNode merged = mergeTwoLists(l1, l2);

        System.out.print("Merged List: ");
        printList(merged);
    }
}

