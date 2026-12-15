class Solution:
    def rotate(self, nums: list[int], k: int) -> None:
        n = len(nums)
        if n == 0:
            return

        k = k % n
        t = n - k

        d = nums[t:]
        del nums[t:]
        nums[:0] = d