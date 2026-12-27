class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        map = {}
        for i in range(len(nums)):
            key = target - nums[i]
            if key in map:
                return [map[key], i]
            map[nums[i]] = i
        return None