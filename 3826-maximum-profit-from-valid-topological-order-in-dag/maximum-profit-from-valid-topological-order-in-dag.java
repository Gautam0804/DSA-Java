
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int totalMasks = 1 << n;

        int[] need = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            need[v] |= (1 << u);
        }

        int[] dp = new int[totalMasks];

        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                int bit = 1 << i;

                if ((mask & bit) != 0) {
                    continue;
                }

                if ((mask & need[i]) != need[i]) {
                    continue;
                }

                int newMask = mask | bit;

                int profit = dp[mask] + score[i] * position;

                dp[newMask] = Math.max(dp[newMask], profit);
            }
        }

        return dp[totalMasks - 1];
    }
}
