package day9;


public class RotateLinkedList {
    public static void main(String[] args) {
        // Example test
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        int k = 2;

        ListNode newHead = rotateRight(head, k);
        printList(newHead);  // Expected Output: 4 -> 5 -> 1 -> 2 -> 3
    }

    // Function to rotate the linked list
    static ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) return head;

        // Step 1️⃣: Find the length of the linked list
        ListNode temp = head;
        int length = 1;
        while (temp.next != null) {
            temp = temp.next;
            length++;
        }

        // Step 2️⃣: Make the list circular by connecting the tail to the head
        temp.next = head;

        // Step 3️⃣: Find the new head position
        // k might be greater than length, so take modulo
        k = k % length;
        int stepsToNewHead = length - k;

        // Step 4️⃣: Traverse to the new head and break the circle
        ListNode newTail = temp;
        while (stepsToNewHead-- > 0) {
            newTail = newTail.next;
        }

        // New head will be next of newTail
        ListNode newHead = newTail.next;
        // Break the cycle
        newTail.next = null;

        return newHead;
    }

    // Helper function to print the linked list
    static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }
}

// Definition for singly-linked list
class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
        this.next = null;
    }
}
