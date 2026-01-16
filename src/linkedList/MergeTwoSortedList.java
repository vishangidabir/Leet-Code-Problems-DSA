package linkedList;

class ListNode {
    int val;
    ListNode next;

    ListNode() {

    }
    ListNode(int val) {
        this.val = val;
    }
    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

public class MergeTwoSortedList {

    public ListNode mergeTwoListsRecursive(ListNode h1, ListNode h2) {
        if (h1 == null) return h2;
        if (h2 == null) return h1;

        if (h1.val < h2.val) {
            h1.next = mergeTwoListsRecursive(h1.next, h2);
            return h1;
        } else {
            h2.next = mergeTwoListsRecursive(h1, h2.next);
            return h2;
        }
    }

    public ListNode mergeTwoListsIterative(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(-1);
        ListNode current = dummy;

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                current.next = list1;
                list1 = list1.next;
            } else {
                current.next = list2;
                list2 = list2.next;
            }
            current = current.next;
        }
        if (list1 != null) current.next = list1;
        else current.next = list2;

        return dummy.next;
    }

    public static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val + " -> ");
            head = head.next;
        }
        System.out.println("NULL");
    }
    public static void main(String[] args) {
        MergeTwoSortedList tool = new MergeTwoSortedList();

        // Creating List 1: 1 -> 3 -> 5
        ListNode l1 = new ListNode(1, new ListNode(3, new ListNode(5)));
        // Creating List 2: 2 -> 4 -> 6
        ListNode l2 = new ListNode(2, new ListNode(4, new ListNode(6)));

        System.out.println("Merging List 1 and List 2...");
        ListNode mergedHead = tool.mergeTwoListsRecursive(l1, l2);

        printList(mergedHead);
    }
    }
}