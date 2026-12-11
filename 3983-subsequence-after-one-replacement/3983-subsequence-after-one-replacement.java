class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        // pref[i] = smallest index in t where s[0..i-1] finishes matching as a subsequence
        // (m means it cannot be matched)
        int[] pref = new int[n + 1];
        pref[0] = -1;
        int idx = 0;
        for (int i = 0; i < n; i++) {
            while (idx < m && t.charAt(idx) != s.charAt(i)) {
                idx++;
            }
            if (idx < m) {
                pref[i + 1] = idx;
                idx++;
            } else {
                pref[i + 1] = m;
            }
        }

        // If s is already a subsequence of t, 0 replacements are needed
        if (pref[n] < m) {
            return true;
        }

        // suf[i] = largest index in t where s[i..n-1] starts matching from the right
        // (-1 means it cannot be matched)
        int[] suf = new int[n + 1];
        suf[n] = m;
        idx = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (idx >= 0 && t.charAt(idx) != s.charAt(i)) {
                idx--;
            }
            if (idx >= 0) {
                suf[i] = idx;
                idx--;
            } else {
                suf[i] = -1;
            }
        }

        // Try replacing s[i] with a character placed at some index k in t
        for (int i = 0; i < n; i++) {
            int leftEnd = pref[i];
            int rightStart = suf[i + 1];

            // Prefix s[0..i-1] must match and suffix s[i+1..n-1] must match
            if (leftEnd == m || rightStart == -1) {
                continue;
            }

            // Need at least one index k in t strictly between leftEnd and rightStart
            if (leftEnd + 1 < rightStart) {
                return true;
            }
        }

        return false;
    }
}
