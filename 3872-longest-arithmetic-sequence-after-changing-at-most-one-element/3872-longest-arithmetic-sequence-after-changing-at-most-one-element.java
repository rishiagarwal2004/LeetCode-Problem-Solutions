class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] left = new int[n];
        left[0] = 1;
        left[1] = 2;
        int ans = 2;

        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            ans = Math.max(ans, left[i]);
        }

        int[] right = new int[n];
        right[n - 1] = 1;
        right[n - 2] = 2;
        ans = Math.max(ans, right[n - 2]);

        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
            ans = Math.max(ans, right[i]);
        }

        // Change leftmost or rightmost element to extend the neighbor run
        ans = Math.max(ans, right[1] + 1);
        ans = Math.max(ans, left[n - 2] + 1);

        // Change a middle element nums[i]
        for (int i = 1; i < n - 1; i++) {
            ans = Math.max(ans, left[i - 1] + 1);
            ans = Math.max(ans, right[i + 1] + 1);

            long span = (long) nums[i + 1] - nums[i - 1];
            if (span % 2 == 0) {
                long diff = span / 2;

                int lLen = 1;
                if (i >= 2 && (long) nums[i - 1] - nums[i - 2] == diff) {
                    lLen = left[i - 1];
                }

                int rLen = 1;
                if (i + 2 < n && (long) nums[i + 2] - nums[i + 1] == diff) {
                    rLen = right[i + 1];
                }

                ans = Math.max(ans, lLen + rLen + 1);
            }
        }

        return Math.min(ans, n);
    }
}
