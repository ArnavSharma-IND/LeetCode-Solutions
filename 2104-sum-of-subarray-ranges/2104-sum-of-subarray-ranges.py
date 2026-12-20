class Solution:
    def subArrayRanges(self, nums: list[int]) -> int:
        
        # def sum_contribution(is_max:True)-> int:
        #     n=len(nums)
        #     left=[0]*n
        #     right=[0]*n
        #     stack=[]

        #     for i in range(n):
        #         while stack and (nums[stack[-1]] <= nums[i] if is_max else nums[stack[-1]] >= nums[i]):
        #             stack.pop()
        #         left[i]=stack[-1] if stack else -1
        #         stack.append(i)
        #     stack.clear()

        #     for i in range(n-1,-1,-1):
        #         while stack and (nums[stack[-1]] < nums[i] if is_max else nums[stack[-1]] > nums[i]):
        #             stack.pop()
        #         right[i]=stack[-1] if stack else n
        #         stack.append(i)
        #     return sum(nums[i]*(i-left[i])*(right[i]-i) for i in range(n))

        # return sum_contribution(True) - sum_contribution(False)


        stack=[]
        n=len(nums)
        max_sum=0
        min_sum=0
        for i in range(n+1):
            while stack and (i==n or nums[stack[-1]] <= nums[i]):
                mid = stack.pop()
                left=stack[-1] if stack else -1
                max_sum += (i-mid)*(mid-left)*nums[mid]
            stack.append(i)

        stack.pop()

        for i in range(n+1):
            while stack and (i==n or nums[stack[-1]] >= nums[i]):
                mid = stack.pop()
                left=stack[-1] if stack else -1
                min_sum += (i-mid)*(mid-left)*nums[mid]
            stack.append(i)

        return max_sum - min_sum