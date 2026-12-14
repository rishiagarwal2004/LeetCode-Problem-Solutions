class Solution {
    public int countPyramids(int[][] grid) {
        return countUpright(grid) + countInverse(grid);
    }

    // Counts upright pyramids with apex at (r, c)
    private int countUpright(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        int count = 0;

        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r == m - 1 || c == 0 || c == n - 1) {
                        dp[r][c] = 1;
                    } else {
                        int minBase = Math.min(
                            dp[r + 1][c],
                            Math.min(dp[r + 1][c - 1], dp[r + 1][c + 1])
                        );
                        dp[r][c] = 1 + minBase;
                        // A pyramid needs height >= 2 (> 1 fertile cell),
                        // so height h contributes (h - 1) valid pyramids.
                        count += dp[r][c] - 1;
                    }
                }
            }
        }
        return count;
    }

    // Counts upside-down (inverse) pyramids with apex at (r, c)
    private int countInverse(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        int count = 0;

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r == 0 || c == 0 || c == n - 1) {
                        dp[r][c] = 1;
                    } else {
                        int minBase = Math.min(
                            dp[r - 1][c],
                            Math.min(dp[r - 1][c - 1], dp[r - 1][c + 1])
                        );
                        dp[r][c] = 1 + minBase;
                        count += dp[r][c] - 1;
                    }
                }
            }
        }
        return count;
    }
}
