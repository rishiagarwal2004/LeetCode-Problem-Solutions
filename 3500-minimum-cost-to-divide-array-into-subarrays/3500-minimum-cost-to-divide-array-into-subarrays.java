import java.util.Arrays;

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        // dp[i] = पहले i elements (0..i-1) को divide करने की minimum cost
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE / 4);
        dp[0] = 0;

        long totalCost = prefixCost[n];
        long kLong = k;

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                long subarrayCost = prefixNums[i] * (prefixCost[i] - prefixCost[j]);
                long suffixPenalty = kLong * (totalCost - prefixCost[j]);
                long candidate = dp[j] + subarrayCost + suffixPenalty;
                if (candidate < dp[i]) {
                    dp[i] = candidate;
                }
            }
        }

        return dp[n];
    }
}
