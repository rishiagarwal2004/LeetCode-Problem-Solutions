class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        int ans = 0;
        long minDiff = Long.MAX_VALUE;
        
        long prefixSum = 0;
        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }
        
        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];
            long suffixSum = totalSum - prefixSum;
            
            long leftAvg = prefixSum / (i + 1);
            // Handle edge case when right part has 0 elements (i == n - 1)
            long rightAvg = (i == n - 1) ? 0 : suffixSum / (n - 1 - i);
            
            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }
        
        return ans;
    }
}
