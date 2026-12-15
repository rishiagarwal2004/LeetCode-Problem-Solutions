import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int rows = land.length;
        int cols = land[0].length;
        List<int[]> result = new ArrayList<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                // Found the top-left corner of an unvisited farmland group
                if (land[r][c] == 1) {
                    int r2 = r;
                    int c2 = c;

                    // Expand downwards to find the bottom row of the rectangle
                    while (r2 + 1 < rows && land[r2 + 1][c] == 1) {
                        r2++;
                    }

                    // Expand rightwards to find the rightmost column of the rectangle
                    while (c2 + 1 < cols && land[r][c2 + 1] == 1) {
                        c2++;
                    }

                    // Mark the entire rectangle as visited (0) so it isn't counted again
                    for (int i = r; i <= r2; i++) {
                        for (int j = c; j <= c2; j++) {
                            land[i][j] = 0;
                        }
                    }

                    result.add(new int[]{r, c, r2, c2});
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
