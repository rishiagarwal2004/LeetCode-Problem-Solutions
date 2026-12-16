import java.util.Arrays;

class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        
        Arrays.fill(left, 1);
        Arrays.fill(right, 1);
        
        int ans = 1;
        
        // 1. Longest non-decreasing subarray ending at index i
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
                ans = Math.max(ans, left[i]);
            }
        }
        
        // 2. Longest non-decreasing subarray starting at index i
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }
        
        // 3. Evaluate replacing each element nums[i]
        for (int i = 0; i < n; i++) {
            int leftLen = (i - 1 < 0) ? 0 : left[i - 1];
            int rightLen = (i + 1 >= n) ? 0 : right[i + 1];
            
            // If left and right segments cannot connect through index i
            if (i - 1 >= 0 && i + 1 < n && nums[i - 1] > nums[i + 1]) {
                ans = Math.max(ans, Math.max(leftLen + 1, rightLen + 1));
            } else {
                // Replace nums[i] with a value between nums[i - 1] and nums[i + 1]
                ans = Math.max(ans, leftLen + rightLen + 1);
            }
        }
        
        return ans;
    }
}
