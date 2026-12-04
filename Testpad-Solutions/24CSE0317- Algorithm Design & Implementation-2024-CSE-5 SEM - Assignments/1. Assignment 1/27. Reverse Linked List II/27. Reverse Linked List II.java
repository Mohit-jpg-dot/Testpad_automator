class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || left == right) {
            return head;
        }
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        for (int i = 0; i < left - 1; i++) {
            prev = prev.next;
        }
        ListNode curr = prev.next;
        ListNode nextNode = null;
        ListNode subListHead = curr;
        ListNode reversedPrev = null;
        for (int i = 0; i <= right - left; i++) {
            nextNode = curr.next;
            curr.next = reversedPrev;
            reversedPrev = curr;
            curr = nextNode;
        }
        prev.next = reversedPrev;
        subListHead.next = curr;
        return dummy.next;
    }
}