
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        // Store allowed replacements
        boolean[][] map = new boolean[128][128];

        for (char[] m : mappings) {
            map[m[0]][m[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        // Check every possible window
        for (int i = 0; i <= n - m; i++) {

            boolean valid = true;

            for (int j = 0; j < m; j++) {

                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                if (a != b && !map[a][b]) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                return true;
            }
        }

        return false;
    }
}
