import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        // pre[v] stores a bitmask of all nodes u with a directed edge u -> v
        int[] pre = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            pre[v] |= (1 << u);
        }

        int totalMasks = 1 << n;
        // dp[mask] = maximum profit after processing the subset of nodes in mask
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {
            if (dp[mask] == -1) {
                continue;
            }
            // Next placed node gets the 1-based position (count of placed nodes + 1)
            int pos = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {
                // Skip if v is already placed or not all its prerequisites are in mask
                if (((mask >> v) & 1) == 1 || (mask & pre[v]) != pre[v]) {
                    continue;
                }
                int nextMask = mask | (1 << v);
                dp[nextMask] = Math.max(dp[nextMask], dp[mask] + pos * score[v]);
            }
        }

        return dp[totalMasks - 1];
    }
}
