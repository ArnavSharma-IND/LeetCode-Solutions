# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def reverse(self, head):
        prev = None
        while head:
            nxt = head.next
            head.next = prev
            prev = head
            head = nxt
        return prev

    def isPalindrome(self, head):
        if not head or not head.next:
            return True

        slow = fast = head
        prev = None

        while fast and fast.next:
            prev = slow
            slow = slow.next
            fast = fast.next.next

        if fast:
            slow = slow.next

        prev.next = None
        second = self.reverse(slow)

        while head and second:
            if head.val != second.val:
                return False
            head = head.next
            second = second.next

        return True
        