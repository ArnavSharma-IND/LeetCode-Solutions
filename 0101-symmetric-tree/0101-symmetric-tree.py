# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def isSymmetric(self, root: TreeNode | None) -> bool:
        if root == None :
            return True
        return self.isMirror(root.left, root.right)
    def isMirror(self, leftRoot, rightRoot):
        if leftRoot == None and rightRoot == None :
            return True
        if leftRoot == None or rightRoot == None :
            return False
        return (leftRoot.val == rightRoot.val and self.isMirror(leftRoot.left, rightRoot.right) and self.isMirror(leftRoot.right, rightRoot.left))