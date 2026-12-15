class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int max = 0, m = grid.length, n = grid[0].length;

        Queue<int[]> q = new LinkedList<>();
        boolean vis[][] = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    q.add(new int[] {i, j});
                    int count = 0;
                    vis[i][j] = true;

                    while (!q.isEmpty()) {
                        count++;

                        int node[] = q.remove();
                        int drow[] = {0, -1, 0, 1}, dcol[] = {-1, 0, 1, 0};

                        for (int k = 0; k < 4; k++) {
                            int row = node[0] + drow[k], col = node[1] + dcol[k];

                            if (row >= 0 && row < m && col >= 0 && col < n && grid[row][col] == 1
                                && !vis[row][col]) {
                                q.add(new int[] {row, col});
                                vis[row][col] = true;
                            }
                        }
                    }

                    max = Math.max(max, count);
                }
            }
        }

        return max;
    }
}
