class Solution {
    public ListNode deleteDuplicates(ListNode head) {

        if (head == null || head.next == null) {
            return head;
        }

        ListNode dummy = new ListNode(-1);
        dummy.next = head;

        ListNode prev = dummy;
        ListNode curr = head;

        while (curr != null) {

            if (curr.next != null &&
                curr.val == curr.next.val) {

                // Skip all duplicate nodes
                while (curr.next != null &&
                       curr.val == curr.next.val) {

                    curr = curr.next;
                }

                // Skip the last duplicate too
                prev.next = curr.next;

            } else {

                // Current node is unique
                prev = prev.next;
            }

            curr = curr.next;
        }

        return dummy.next;
    }
}
