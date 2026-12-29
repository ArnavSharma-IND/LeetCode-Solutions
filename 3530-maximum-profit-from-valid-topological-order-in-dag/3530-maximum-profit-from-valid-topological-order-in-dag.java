
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] pre = new int[n];

        for (int[] edge : edges) {
            pre[edge[1]] |= (1 << edge[0]);
        }

        int total = 1 << n;

        long[] dp = new long[total];

        java.util.Arrays.fill(dp, Long.MIN_VALUE);
        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == Long.MIN_VALUE) {
                continue;
            }

            int pos = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {

                if ((mask & (1 << v)) != 0) {
                    continue;
                }

                if ((pre[v] & mask) == pre[v]) {

                    int newMask = mask | (1 << v);

                    long profit = dp[mask] + (long) score[v] * pos;

                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }

        return (int) dp[total - 1];
    }
}
