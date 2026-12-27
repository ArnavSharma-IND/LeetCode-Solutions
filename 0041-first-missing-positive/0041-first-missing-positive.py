class Solution:
    def firstMissingPositive(self, nums: list[int]) -> int:
        setn=set(nums)
        for i in range(1,len(nums)+1):
            if i not in setn:
                return i
        return max(nums)+1
                