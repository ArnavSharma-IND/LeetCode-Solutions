class Solution:
    def trap(self, height: list[int]) -> int:
        l = 0
        r = len(height) -1
        lmax = height[l]
        rmax = height[r]
        count = 0
        while l<r:
            if lmax < rmax:
                l += 1
                if height[l] > lmax:
                    lmax = height[l]
                else:
                    count += lmax-height[l]
            else:
                r-=1
                if height[r] > rmax:
                    rmax = height[r]
                else:
                    count += rmax-height[r]
        return count


        