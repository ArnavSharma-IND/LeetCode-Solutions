# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution:
    def deleteDuplicates(self, head: ListNode | None) -> ListNode | None:

        if head is None or head.next is None:
            return head

        dummy = ListNode(-1)
        dummy.next = head

        prev = dummy
        curr = head

        while curr is not None and curr.next is not None:

            if curr.val == curr.next.val:

                while curr.next is not None and curr.val == curr.next.val:
                    curr = curr.next

                prev.next = curr.next

            else:
                prev = prev.next

            curr = curr.next

        return dummy.next
