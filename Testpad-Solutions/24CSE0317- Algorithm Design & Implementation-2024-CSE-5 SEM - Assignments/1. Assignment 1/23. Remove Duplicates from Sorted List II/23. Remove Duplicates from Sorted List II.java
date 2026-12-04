class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null) return null;
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        ListNode curr = head;
        while (curr != null) {
            boolean hasDuplicate = false;
            while (curr.next != null && curr.val == curr.next.val) {
                hasDuplicate = true;
                curr = curr.next;
            }
            if (hasDuplicate) {
                prev.next = curr.next;
            } else {
                prev = curr;
            }
            curr = curr.next;
        }
        return dummy.next;
    }
}