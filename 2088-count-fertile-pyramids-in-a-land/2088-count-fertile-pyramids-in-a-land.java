class Solution {
    public int countPyramids(int[][] grid) {
        // normal pyramids + inverse pyramids
        return count(grid, false) + count(grid, true);
    }

    private int count(int[][] grid, boolean inverse) {
        int m = grid.length;
        int n = grid[0].length;
        int[] below = new int[n];
        int total = 0;

        // Start from the base of the pyramid and move towards the apex
        for (int k = 0; k < m; k++) {
            int i = inverse ? k : m - 1 - k;
            int[] curr = new int[n];

            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) continue;

                curr[j] = 1;

                if (j > 0 && j < n - 1) {
                    int min = Math.min(below[j],
                              Math.min(below[j - 1], below[j + 1]));
                    curr[j] = min + 1;
                }

                total += curr[j] - 1;
            }
            below = curr;
        }
        return total;
    }
}