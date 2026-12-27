
class Solution:

    def threeSum(self, nums: list[int]) -> list[list[int]]:

        nums.sort()
        result = []

        for i in range(len(nums) - 2):

            # Skip duplicate elements
            if i > 0 and nums[i] == nums[i - 1]:
                continue

            target = -nums[i]

            pairs = self.two_sum(nums, i + 1, target)

            for pair in pairs:
                result.append([nums[i]] + pair)

        return result

    # Separate 2Sum function
    def two_sum(self, nums, start, target):

        pairs = []
        left, right = start, len(nums) - 1

        while left < right:

            total = nums[left] + nums[right]

            if total == target:

                pairs.append([nums[left], nums[right]])

                left += 1
                right -= 1

                # Skip duplicates
                while left < right and nums[left] == nums[left - 1]:
                    left += 1

                while left < right and nums[right] == nums[right + 1]:
                    right -= 1

            elif total < target:
                left += 1

            else:
                right -= 1

        return pairs
