class Solution {
    private static final int OFFSET = 1000;
    private Boolean[][][] memo;
    private String s1;
    private String s2;
    private int m;
    private int n;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.m = s1.length();
        this.n = s2.length();
        this.memo = new Boolean[m + 1][n + 1][2001];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == m && j == n) {
            return diff == 0;
        }
        int idx = diff + OFFSET;
        if (memo[i][j][idx] != null) {
            return memo[i][j][idx];
        }

        boolean ans = false;

        if (i < m && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < m && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + num)) {
                    ans = true;
                    break;
                }
            }
        } else if (j < n && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < n && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - num)) {
                    ans = true;
                    break;
                }
            }
        } else if (diff > 0) {
            if (j < n) {
                ans = dfs(i, j + 1, diff - 1);
            }
        } else if (diff < 0) {
            if (i < m) {
                ans = dfs(i + 1, j, diff + 1);
            }
        } else {
            if (i < m && j < n && s1.charAt(i) == s2.charAt(j)) {
                ans = dfs(i + 1, j + 1, 0);
            }
        }

        memo[i][j][idx] = ans;
        return ans;
    }
}
