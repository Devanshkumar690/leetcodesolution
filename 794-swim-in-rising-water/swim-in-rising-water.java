class Solution {

    public boolean valid(int r, int c, int m, int n) {
        return r >= 0 && r < m && c >= 0 && c < n;
    }

    public boolean bfs(int[][] grid, int m, int n, int guess) {

        int[] x = {1, -1, 0, 0};
        int[] y = {0, 0, 1, -1};

        Queue<int[]> q = new LinkedList<>();

        boolean[][] vis = new boolean[m][n];

        q.offer(new int[]{0, 0});
        vis[0][0] = true;

        while (!q.isEmpty()) {

            int[] pair = q.poll();

            int row = pair[0];
            int col = pair[1];

            if (row == m - 1 && col == n - 1) {
                return true;
            }

            for (int k = 0; k < 4; k++) {

                int r = row + x[k];
                int c = col + y[k];

                if (valid(r, c, m, n)
                    && !vis[r][c]
                    && guess >= grid[r][c]) {

                    q.offer(new int[]{r, c});
                    vis[r][c] = true;
                }
            }
        }

        return false;
    }

    public int swimInWater(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int low = grid[0][0];
        int high = grid[0][0];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                high = Math.max(high, grid[i][j]);
            }
        }

        int res = 0;

        while (low <= high) {

            int guess = low + (high - low) / 2;

            if (bfs(grid, m, n, guess)) {
                res = guess;
                high = guess - 1;
            } 
            else {
                low = guess + 1;
            }
        }

        return res;
    }
}
