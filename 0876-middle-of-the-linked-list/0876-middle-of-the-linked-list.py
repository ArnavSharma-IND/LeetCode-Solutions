# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def middleNode(self, head: ListNode | None) -> ListNode | None:
        s=f=head
        while f is not None and f.next is not None :
            f=f.next.next
            s=s.next
        return s