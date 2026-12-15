class Solution {
    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {

                if(land[i][j] == 1 &&
                   (i == 0 || land[i-1][j] == 0) &&
                   (j == 0 || land[i][j-1] == 0)) {

                    int endRow = i;
                    int endCol = j;

                    while(endCol < n && land[i][endCol] == 1) {
                        endCol++;
                    }
                    endCol--;


                    while(endRow < m && land[endRow][j] == 1) {
                        endRow++;
                    }
                    endRow--;

                    result.add(new int[]{i, j, endRow, endCol});
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}