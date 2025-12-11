package day8;

/*
 * Reverse Linked List II
 * Problem: Reverse the nodes of a linked list from position left to right.
 * Positions are 1-indexed.
 */

public class ReverseLinkedList2 {

    // Definition for singly-linked list node
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) {
            this.val = val;
        }
    }

    /**
     * Reverses a sublist of the linked list between 'left' and 'right'
     */
    public static ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || left == right) return head;

        // 🟩 Step 1: Create dummy node to simplify edge cases
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;

        // 🟨 Step 2: Move 'prev' pointer just before the 'left' node
        for (int i = 1; i < left; i++) {
            prev = prev.next;
        }

        // 🟦 Step 3: Start reversal
        ListNode curr = prev.next;       // current node at position 'left'
        ListNode nextNode;               // will hold next node temporarily

        // Reverse nodes between left and right
        for (int i = 0; i < right - left; i++) {
            nextNode = curr.next;        // pick next node
            curr.next = nextNode.next;   // skip the next node
            nextNode.next = prev.next;   // link nextNode to the front
            prev.next = nextNode;        // move nextNode to the front of sublist
        }

        // 🟧 Step 4: Return the new head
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

        int left = 2, right = 4;
        head = reverseBetween(head, left, right);

        System.out.print("Reversed List (" + left + " to " + right + "): ");
        printList(head);
    }
}

