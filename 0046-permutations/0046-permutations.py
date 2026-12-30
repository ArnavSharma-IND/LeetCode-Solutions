class Solution:
    def permute(self, nums: list[int]) -> list[list[int]]:

        result = []

        self.backTrack(result, [], nums)

        return result

    def backTrack(self, result, tempList, nums):

        if len(tempList) == len(nums):
            result.append(tempList.copy())

        else:
            for i in range(len(nums)):

                if nums[i] in tempList:
                    continue

                tempList.append(nums[i])

                self.backTrack(result, tempList, nums)

                tempList.pop()
