class Solution:
    def maxProduct(self, nums: list[int]) -> int:
        if not nums :
            return 0
        maxp=nums[0]
        minp=nums[0]
        ans=nums[0]
        for i in range(1,len(nums)):
            if nums[i]>0:
                maxp=max(nums[i],maxp*nums[i])
                minp=min(nums[i],minp*nums[i])
            else:
                temp=maxp
                maxp=max(nums[i],nums[i]*minp)
                minp=min(nums[i],nums[i]*temp)
            ans=max(ans,maxp)
        return ans