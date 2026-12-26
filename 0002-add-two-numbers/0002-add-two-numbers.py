# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def addTwoNumbers(self, l1: ListNode | None, l2: ListNode | None) -> ListNode | None:
        def getNumber(node: ListNode):
            number = 0
            multiplier = 1
            while node:
                number = number + (node.val * multiplier)
                multiplier *= 10
                node = node.next
            
            return number

        
        number1 = getNumber(l1)
        
        node = l2
        number2 = 0
        multiplier = 1
        while node:
            number2 = number2 + (node.val * multiplier)
            multiplier *= 10
            node = node.next
        
        number = number1 + number2
        if not number:
            return ListNode()
         
        digit = number % 10
        head = ListNode(digit)
        number //= 10
        last_node = head
        while number:
            digit = number % 10
            last_node.next = ListNode(digit)
            last_node = last_node.next
            number //= 10

        return head