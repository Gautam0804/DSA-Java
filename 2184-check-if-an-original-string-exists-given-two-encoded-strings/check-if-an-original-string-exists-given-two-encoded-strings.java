class Solution {

    Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {

        memo = new Boolean[s1.length() + 1][s2.length() + 1][2001];

        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        int offset = diff + 1000;

        if (memo[i][j][offset] != null) {
            return memo[i][j][offset];
        }

        if (diff == 0 && i < s1.length() && j < s2.length()
                && s1.charAt(i) == s2.charAt(j)
                && Character.isLetter(s1.charAt(i))) {

            if (dfs(s1, s2, i + 1, j + 1, 0)) {
                return memo[i][j][offset] = true;
            }
        }

        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {

            int num = 0;

            for (int k = i; k < s1.length()
                    && k < i + 3
                    && Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (dfs(s1, s2, k + 1, j, diff + num)) {
                    return memo[i][j][offset] = true;
                }
            }
        }

        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {

            int num = 0;

            for (int k = j; k < s2.length()
                    && k < j + 3
                    && Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (dfs(s1, s2, i, k + 1, diff - num)) {
                    return memo[i][j][offset] = true;
                }
            }
        }

        if (diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            if (dfs(s1, s2, i, j + 1, diff - 1)) {
                return memo[i][j][offset] = true;
            }
        }

        if (diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            if (dfs(s1, s2, i + 1, j, diff + 1)) {
                return memo[i][j][offset] = true;
            }
        }

        return memo[i][j][offset] = false;
    }
}