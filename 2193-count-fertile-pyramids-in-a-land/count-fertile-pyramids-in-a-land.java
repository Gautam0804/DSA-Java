class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length;


        int[][] flipped = new int[m][];
        for (int i = 0; i < m; i++) {
            flipped[i] = grid[m - 1 - i];
        }

        return count(grid) + count(flipped);
    }

    private int count(int[][] g) {
        int m = g.length, n = g[0].length;
        int total = 0;
        int[] prev = g[m - 1].clone(); 

        for (int i = m - 2; i >= 0; i--) {
            int[] cur = new int[n];
            for (int j = 0; j < n; j++) {
                if (g[i][j] == 0) continue;
                if (j == 0 || j == n - 1) {
                    cur[j] = 1;
                } else {
                    cur[j] = Math.min(prev[j - 1], Math.min(prev[j], prev[j + 1])) + 1;
                }
                total += cur[j] - 1;
            }
            prev = cur;
        }
        return total;
    }
}