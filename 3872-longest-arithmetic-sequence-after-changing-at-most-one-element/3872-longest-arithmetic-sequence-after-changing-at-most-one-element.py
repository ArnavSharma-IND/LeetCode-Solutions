class Solution:
    def longestArithmetic(self, nums: List[int]) -> int:
        ans = 0
        n = len(nums)
        i = 1

        while True:
            start = i - 1
            d = nums[i] - nums[i - 1]

            i += 1
            while i < n and nums[i] - nums[i - 1] == d:
                i += 1

            if start >= 2 and nums[start] - nums[start - 2] == d * 2:
                ans = max(ans, i - start + 2)
            else:
                ans = max(ans, i - max(start - 1, 0))

            if i == n:
                return ans

            if i < n - 1 and nums[i + 1] - nums[i - 1] == d * 2:
                j = i + 2
                while j < n and nums[j] - nums[j - 1] == d:
                    j += 1
                ans = max(ans, j - start)
            else:
                ans = max(ans, i - start + 1)