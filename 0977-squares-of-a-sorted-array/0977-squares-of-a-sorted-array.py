class Solution:
    def sortedSquares(self, nums: list[int]) -> list[int]:
        n = len(nums)
        sqr = []
        
        for i in range(n):
            sqr.append(nums[i]*nums[i])
        
        sqr.sort()
        return sqr

            
