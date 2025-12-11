package day8;

/*
 * Reverse Nodes in k-Group
 * Problem: Reverse nodes of a linked list in groups of size k.
 * If the number of nodes is not a multiple of k, the remaining nodes stay as is.
 */

public class ReverseNodesInKGroup {

    // Definition for singly-linked list
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) {
            this.val = val;
        }
    }

    /**
     * Main function to reverse nodes in k-group
     */
    public static ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k <= 1) return head;

        // 🟩 Step 1: Create dummy node for easier head management
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        // prevGroupEnd points to the end of the previous reversed group
        ListNode prevGroupEnd = dummy;

        while (true) {
            // 🟨 Step 2: Find the kth node from prevGroupEnd
            ListNode kth = getKthNode(prevGroupEnd, k);
            if (kth == null) break; // Not enough nodes left to reverse

            // Group boundaries
            ListNode groupStart = prevGroupEnd.next;
            ListNode nextGroupStart = kth.next;

            // 🟦 Step 3: Reverse the current k-group
            ListNode prev = nextGroupStart;
            ListNode curr = groupStart;

            // Standard linked list reversal between groupStart and kth
            while (curr != nextGroupStart) {
                ListNode temp = curr.next;
                curr.next = prev;
                prev = curr;
                curr = temp;
            }

            // 🟧 Step 4: Connect previous group to the newly reversed group
            prevGroupEnd.next = kth;
            prevGroupEnd = groupStart; // move end pointer to end of reversed group
        }

        // Return the new head
        return dummy.next;
    }

    /**
     * Helper function to get the kth node from a given node
     * Returns null if fewer than k nodes remain
     */
    private static ListNode getKthNode(ListNode start, int k) {
        while (start != null && k > 0) {
            start = start.next;
            k--;
        }
        return start;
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

        int k = 3;
        head = reverseKGroup(head, k);

        System.out.print("Reversed in groups of " + k + ": ");
        printList(head);
    }
}

