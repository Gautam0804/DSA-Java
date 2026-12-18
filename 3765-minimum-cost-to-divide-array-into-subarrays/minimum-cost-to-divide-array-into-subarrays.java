class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];

        long INF = Long.MAX_VALUE / 2;

        for (int i = 1; i <= n; i++) {
            dp[i] = INF;
        }

        for (int q = 1; q <= n; q++) {

            for (int p = 0; p < q; p++) {

                long currentCost =
                    dp[p]
                    + prefixCost[p] *
                    (prefixNums[p] - prefixNums[q] - k)
                    + (long) k * prefixCost[n];

                dp[q] = Math.min(dp[q], currentCost);
            }
        }

        return dp[n] + prefixNums[n] * prefixCost[n];
    }
}