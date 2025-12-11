package day8;

    /*
     * LinkedListCycleStart.java
     *
     * Problem: Detect if a linked list has a cycle, and if so,
     *          return the node where the cycle begins.
     *
     * Approach: Floyd’s Cycle Detection Algorithm (Tortoise & Hare)
     * -------------------------------------------------------------
     * 1️⃣ Use two pointers: slow and fast
     *    - slow moves 1 step at a time
     *    - fast moves 2 steps at a time
     *
     * 2️⃣ If there is no cycle:
     *    - fast or fast.next will reach null → return null
     *
     * 3️⃣ If there is a cycle:
     *    - slow and fast will eventually meet somewhere inside the cycle
     *
     * 4️⃣ Once they meet:
     *    - Move slow to the head
     *    - Move both slow and fast one step at a time
     *    - The node where they meet again is the **start of the cycle**
     *
     * Why it works:
     * -------------
     * Let:
     *   L = distance from head to start of cycle
     *   x = distance from start of cycle to meeting point
     *   C = length of cycle
     *
     * When slow and fast meet:
     *   Distance(slow) = L + x
     *   Distance(fast) = L + x + k*C   (k = number of full cycles)
     *   Since fast moves twice as fast → 2(L + x) = L + x + k*C
     *   => L = k*C - x
     *   => If we move one pointer from head and one from meeting point,
     *      both will meet at the cycle start after L steps.
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */

    public class LinkedListCycleStart1 {

        // Node class definition
        static class ListNode {
            int val;
            ListNode next;
            ListNode(int val) {
                this.val = val;
                this.next = null;
            }
        }

        /**
         * Detects the start of the cycle in a linked list.
         * If there is no cycle, returns null.
         */
        public static ListNode detectCycle(ListNode head) {

            if (head == null || head.next == null)
                return null; // no cycle possible in empty or single node list

            // Step 1️⃣: Detect if a cycle exists using two pointers
            ListNode slow = head;
            ListNode fast = head;
            boolean hasCycle = false;

            while (fast != null && fast.next != null) {
                slow = slow.next;         // move 1 step
                fast = fast.next.next;    // move 2 steps

                if (slow == fast) {       // cycle detected
                    hasCycle = true;
                    break;
                }
            }

            if (!hasCycle)
                return null; // no cycle found

            // Step 2️⃣: Find the starting point of the cycle
            slow = head; // move slow to head

            // move both pointers one step at a time
            // they will meet at the start of the cycle
            while (slow != fast) {
                slow = slow.next;
                fast = fast.next;
            }

            // both pointers are now at the start of the cycle
            return slow;
        }

        // 🔧 Helper method to build a linked list with an optional cycle
        private static ListNode buildList(int[] values, int pos) {
            /*
             * values → array of node values
             * pos → index (0-based) where tail connects to form a cycle
             *       if pos = -1 → no cycle
             */
            if (values.length == 0) return null;

            ListNode head = new ListNode(values[0]);
            ListNode curr = head;
            ListNode cycleEntry = null;

            // create the list
            for (int i = 1; i < values.length; i++) {
                curr.next = new ListNode(values[i]);
                curr = curr.next;
                if (i == pos) cycleEntry = curr; // remember cycle start
            }

            if (pos == 0) cycleEntry = head;
            if (pos >= 0) curr.next = cycleEntry; // create cycle

            return head;
        }

        // 🧪 Test the implementation
        public static void main(String[] args) {

            // Example 1: Cycle exists, starts at node with value 2
            int[] vals1 = {3, 2, 0, -4};
            ListNode head1 = buildList(vals1, 1);
            ListNode cycleStart1 = detectCycle(head1);
            System.out.println("Cycle starts at node: " +
                    (cycleStart1 != null ? cycleStart1.val : "null"));

            // Example 2: No cycle
            int[] vals2 = {1, 2, 3, 4, 5};
            ListNode head2 = buildList(vals2, -1);
            ListNode cycleStart2 = detectCycle(head2);
            System.out.println("Cycle starts at node: " +
                    (cycleStart2 != null ? cycleStart2.val : "null"));

            // Example 3: Single node forming a self-cycle
            int[] vals3 = {1};
            ListNode head3 = buildList(vals3, 0);
            ListNode cycleStart3 = detectCycle(head3);
            System.out.println("Cycle starts at node: " +
                    (cycleStart3 != null ? cycleStart3.val : "null"));
        }
    }

