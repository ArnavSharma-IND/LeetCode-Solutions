class Solution:
    def maxProfit(self, prices: list[int]) -> int:
        minval=prices[0]
        maxval=0
        for i in range(len(prices)):
            if prices[i]<minval:
                minval=prices[i]
            profit=prices[i]-minval
            if maxval<profit:
                maxval=profit
        return maxval
        