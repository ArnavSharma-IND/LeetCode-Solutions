class Solution:
    def findMaxConsecutiveOnes(self, nums: list[int]) -> int:
        ans=0
        currCount=0
        for i in range(len(nums)):
            if(nums[i]==0):
                currCount=0
            else:
                currCount+=1
            if(currCount>ans):
                ans=currCount
        return ans