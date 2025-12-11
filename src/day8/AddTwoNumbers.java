package day8;

/*
 * AddTwoNumbers.java
 *
 * Problem: Add two numbers represented by linked lists.
 * Digits are stored in reverse order.
 *
 * Example:
 *  (2 -> 4 -> 3)
 *+ (5 -> 6 -> 4)
 *  --------------
 *  (7 -> 0 -> 8)
 *
 * Explanation: 342 + 465 = 807
 */

public class AddTwoNumbers {

    // Definition for singly-linked list node
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) {
            this.val = val;
        }
    }

    /**
     * Adds two numbers represented as linked lists.
     * Each node contains one digit, and the digits are stored in reverse order.
     *
     * @param l1 - first linked list
     * @param l2 - second linked list
     * @return head of new linked list representing the sum
     */
    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        // Dummy head node (simplifies edge cases)
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

        int carry = 0; // carry for addition

        // Traverse both lists
        while (l1 != null || l2 != null) {
            int x = (l1 != null) ? l1.val : 0; // get value from l1 or 0
            int y = (l2 != null) ? l2.val : 0; // get value from l2 or 0

            int sum = x + y + carry;  // sum current digits + carry
            carry = sum / 10;         // compute carry for next step
            int digit = sum % 10;     // current digit to store in node

            // Create new node for the sum digit
            curr.next = new ListNode(digit);
            curr = curr.next;

            // Move pointers ahead
            if (l1 != null) l1 = l1.next;
            if (l2 != null) l2 = l2.next;
        }

        // If carry remains (e.g. 5 + 5 = 10)
        if (carry > 0) {
            curr.next = new ListNode(carry);
        }

        return dummy.next; // skip dummy node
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

    // 🧪 Test the implementation
    public static void main(String[] args) {
        // Create first number: 342 represented as (2 -> 4 -> 3)
        ListNode l1 = new ListNode(2);
        l1.next = new ListNode(4);
        l1.next.next = new ListNode(3);

        // Create second number: 465 represented as (5 -> 6 -> 4)
        ListNode l2 = new ListNode(5);
        l2.next = new ListNode(6);
        l2.next.next = new ListNode(4);

        System.out.print("First Number:  ");
        printList(l1);
        System.out.print("Second Number: ");
        printList(l2);

        // Add both numbers
        ListNode result = addTwoNumbers(l1, l2);

        System.out.print("Sum: ");
        printList(result);
    }
}
