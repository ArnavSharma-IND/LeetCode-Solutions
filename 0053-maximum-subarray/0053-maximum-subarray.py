class Solution:
    def maxSubArray(self, nums: list[int]) -> int:
        maximum=nums[0]
        ans=0
        for i in range(len(nums)):
            if ans<0:
                ans=0
            ans+=nums[i]
            if ans>maximum:
                maximum=ans
        return maximum