package day8;

public class LinkedListCycleStart {

    // Definition for singly-linked list node
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) {
            this.val = val;
        }
    }

    // Function to detect the start of cycle in a linked list
    public static ListNode detectCycle(ListNode head) {

        if (head == null || head.next == null)
            return null;  // No cycle possible in empty or single node list

        ListNode slow = head;
        ListNode fast = head;

        // Step 1️⃣: Detect if a cycle exists
        while (fast != null && fast.next != null) {
            slow = slow.next;          // move 1 step
            fast = fast.next.next;     // move 2 steps

            if (slow == fast) {        // meeting point found — cycle exists
                break;
            }
        }

        // If no cycle was detected
        if (fast == null || fast.next == null)
            return null;

        // Step 2️⃣: Find the start node of the cycle
        slow = head;   // move slow pointer to the head

        // move both pointers one step at a time until they meet
        while (slow != fast) {
            slow = slow.next;
            fast = fast.next;
        }

        // both pointers now point to the start of the cycle
        return slow;
    }

    // 🧪 Example usage
    public static void main(String[] args) {
        // Create list: 3 -> 2 -> 0 -> -4
        //                  ^         |
        //                  |_________|
        ListNode head = new ListNode(3);
        head.next = new ListNode(2);
        head.next.next = new ListNode(0);
        head.next.next.next = new ListNode(-4);
        head.next.next.next.next = head.next; // create cycle at node 2

        ListNode start = detectCycle(head);
        System.out.println("Cycle starts at node with value: " +
                (start != null ? start.val : "null"));
    }
}
