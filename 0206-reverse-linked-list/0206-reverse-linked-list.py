# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution:
    def reverse(self, node: ListNode | None) -> ListNode | None:
        if node is None or node.next is None:
            return node

        newHead = self.reverse(node.next)

        front = node.next
        front.next = node
        node.next = None

        return newHead

    def reverseList(self, head: ListNode | None) -> ListNode | None:
        return self.reverse(head)
