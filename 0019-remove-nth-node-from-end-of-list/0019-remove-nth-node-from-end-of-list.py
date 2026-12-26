# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def removeNthFromEnd(self, head: ListNode | None, n: int) -> ListNode | None:
        s=f=head
        for i in range(n+1):
            if f==None:
                head=head.next
                return head
            f=f.next
        while f is not None :
            s=s.next
            f=f.next
        s.next=s.next.next
        return head