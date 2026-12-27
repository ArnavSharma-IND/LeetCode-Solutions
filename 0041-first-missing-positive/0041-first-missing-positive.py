class Solution:
    def firstMissingPositive(self, nums: list[int]) -> int:
        n=len(nums)

        for i in range(n):
            ele=nums[i]
            while nums[i]>0 and nums[i]<=n and nums[ele-1]!=nums[i]:
                temp=nums[ele-1]
                nums[ele-1]=nums[i]
                nums[i]=temp
                ele=nums[i]
                
        for i in range(n):
            if nums[i]!=i+1 :
                return i+1

        return n+1