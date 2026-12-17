class Solution:
    def sortedSquares(self, nums: list[int]) -> list[int]:
        left=0
        right=len(nums)-1
        index=len(nums)-1
        result=[0]*len(nums)
        while left<=right:
            l=nums[left]**2
            r=nums[right]**2
            if l>r:
                result[index]=l
                left+=1
            else:
                result[index]=r
                right-=1
            index-=1
        return result