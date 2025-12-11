package day9;


public class IntersectionPoint {
    public static void main(String[] args) {
        // Create two linked lists that intersect
        ListNode common = new ListNode(8);
        common.next = new ListNode(4);
        common.next.next = new ListNode(5);

        ListNode headA = new ListNode(4);
        headA.next = new ListNode(1);
        headA.next.next = common; // intersection starts here

        ListNode headB = new ListNode(5);
        headB.next = new ListNode(6);
        headB.next.next = new ListNode(1);
        headB.next.next.next = common; // same intersection point

        ListNode intersection = getIntersectionNode(headA, headB);
        if (intersection != null)
            System.out.println("Intersection at node value: " + intersection.val);
        else
            System.out.println("No intersection found");
    }

    // Function to find intersection point
    static ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) return null;

        ListNode a = headA;
        ListNode b = headB;

        // Traverse both lists
        // When one pointer reaches the end, move it to the start of the other list
        // Eventually, both will either meet at the intersection or end as null
        while (a != b) {
            a = (a == null) ? headB : a.next;
            b = (b == null) ? headA : b.next;
        }

        // Either they meet at intersection node or both become null
        return a;
    }
}

// Definition for singly-linked list
//class ListNode {
//    int val;
//    ListNode next;
//
//    ListNode(int val) {
//        this.val = val;
//        this.next = null;
//    }
//}

