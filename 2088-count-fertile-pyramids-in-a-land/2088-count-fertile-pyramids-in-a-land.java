class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length;

        // dpUp[i][j] = height of the largest NORMAL pyramid with apex at (i,j)
        // (apex on top, widening downward) — built bottom row upward
        int[][] dpUp = new int[m][n];
        // dpDown[i][j] = height of the largest INVERSE pyramid with apex at (i,j)
        // (apex on bottom, widening upward) — built top row downward
        int[][] dpDown = new int[m][n];

        long total = 0;

        // normal pyramids: process rows bottom-to-top
        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    dpUp[i][j] = 0;
                    continue;
                }
                if (i == m - 1 || j == 0 || j == n - 1) {
                    dpUp[i][j] = 1; // bottom row or edge column: can't extend further
                } else {
                    dpUp[i][j] = Math.min(dpUp[i + 1][j - 1],
                                  Math.min(dpUp[i + 1][j], dpUp[i + 1][j + 1])) + 1;
                }
                total += dpUp[i][j] - 1; // heights 2..dpUp[i][j] are all valid pyramids here
            }
        }

        // inverse pyramids: process rows top-to-bottom
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    dpDown[i][j] = 0;
                    continue;
                }
                if (i == 0 || j == 0 || j == n - 1) {
                    dpDown[i][j] = 1;
                } else {
                    dpDown[i][j] = Math.min(dpDown[i - 1][j - 1],
                                    Math.min(dpDown[i - 1][j], dpDown[i - 1][j + 1])) + 1;
                }
                total += dpDown[i][j] - 1;
            }
        }

        return (int) total;
    }
}