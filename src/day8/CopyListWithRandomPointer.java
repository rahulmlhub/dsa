package day8;
/*
 * Copy List with Random Pointer
 * Problem: Given a linked list with next and random pointers,
 *          return a deep copy of it.
 */

public class CopyListWithRandomPointer {

    // Definition for a Node in the linked list
    static class Node {
        int val;
        Node next;
        Node random;

        Node(int val) {
            this.val = val;
            this.next = null;
            this.random = null;
        }
    }

    public static Node copyRandomList(Node head) {
        if (head == null) return null;

        // 🟩 Step 1: Create new nodes and insert them after each original node
        Node curr = head;
        while (curr != null) {
            Node newNode = new Node(curr.val); // clone node
            newNode.next = curr.next;
            curr.next = newNode;
            curr = newNode.next; // move to next original node
        }

        // 🟨 Step 2: Assign random pointers for the cloned nodes
        curr = head;
        while (curr != null) {
            if (curr.random != null) {
                // curr.next is the cloned node
                curr.next.random = curr.random.next; // assign cloned random
            }
            curr = curr.next.next; // move to next original node
        }

        // 🟦 Step 3: Separate the two lists (original and cloned)
        curr = head;
        Node pseudoHead = new Node(0); // dummy head for new list
        Node copyCurr = pseudoHead;

        while (curr != null) {
            Node cloned = curr.next;   // this is the copied node
            curr.next = cloned.next;   // restore original 'next' pointer
            copyCurr.next = cloned;    // add clone to new list
            copyCurr = copyCurr.next;
            curr = curr.next;          // move to next original node
        }

        // Return the deep-copied list
        return pseudoHead.next;
    }

    // Utility function for testing
    public static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            int randomVal = (temp.random != null) ? temp.random.val : -1;
            System.out.println("Node " + temp.val + " -> Random: " + randomVal);
            temp = temp.next;
        }
        System.out.println();
    }

    // 🧪 Example usage
    public static void main(String[] args) {
        Node n1 = new Node(7);
        Node n2 = new Node(13);
        Node n3 = new Node(11);
        Node n4 = new Node(10);
        Node n5 = new Node(1);

        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;

        n1.random = null;
        n2.random = n1;
        n3.random = n5;
        n4.random = n3;
        n5.random = n1;

        System.out.println("Original list:");
        printList(n1);

        Node clonedHead = copyRandomList(n1);

        System.out.println("Cloned list:");
        printList(clonedHead);
    }
}

