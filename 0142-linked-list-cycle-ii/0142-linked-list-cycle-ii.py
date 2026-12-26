# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, x):
#         self.val = x
#         self.next = None

class Solution:
    def detectCycle(self, head: Optional[ListNode]) -> Optional[ListNode]:
        if head is None:
            return None
        hare=head
        turtle=head
        while head is not None and head.next is not None:
            turtle=turtle.next
            hare=hare.next.next
            if hare==turtle :
                start=head
                while start is not turtle :
                    start=start.next
                    turtle=turtle.next
                return start
        return None