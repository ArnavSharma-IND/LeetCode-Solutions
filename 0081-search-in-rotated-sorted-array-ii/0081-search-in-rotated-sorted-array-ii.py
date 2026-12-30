class Solution:
    def search(self, nums: list[int], target: int) -> bool:
        s=set(nums)
        for i in s : 
            if i == target :
                return True
        return False