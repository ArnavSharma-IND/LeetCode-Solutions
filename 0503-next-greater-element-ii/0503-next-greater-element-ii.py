
class Solution:
    def nextGreaterElements(self, nums: List[int]) -> List[int]:
        n = len(nums)
        ans = [-1] * n
        stack = []

        for i in range(2 * n):
            idx = i % n
            curr = nums[idx]

            while stack and nums[stack[-1]] < curr:
                ans[stack.pop()] = curr

            if i < n:
                stack.append(idx)

        return ans
