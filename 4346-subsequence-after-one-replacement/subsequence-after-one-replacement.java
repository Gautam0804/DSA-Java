class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        int INF = m + 1;

        int[] pre = new int[n + 1];
        java.util.Arrays.fill(pre, INF);
        pre[0] = 0;
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) j++;
            if (j == m) break;
            j++;
            pre[i + 1] = j;
        }

        if (pre[n] <= m) return true; 


        int[] suf = new int[n + 1];
        java.util.Arrays.fill(suf, -1);
        suf[n] = m;
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            if (j < 0) break;
            suf[i] = j;
            j--;
        }

        for (int i = 0; i < n; i++) {
            if (pre[i] < INF && suf[i + 1] >= 0 && pre[i] < suf[i + 1]) {
                return true;
            }
        }
        return false;
    }
}