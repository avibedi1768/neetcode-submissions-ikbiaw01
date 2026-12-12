class Solution {
    public int numIslands(char[][] grid) {
        int count = 0;
        int drow[] = {-1, 0, 1, 0}, dcol[] = {0, 1, 0, -1};

        int m = grid.length, n = grid[0].length;
        boolean vis[][] = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (!vis[i][j] && grid[i][j] == '1') {
                    vis[i][j] = true;
                    count++;

                    Queue<int[]> q = new LinkedList<>();
                    q.add(new int[] {i, j});

                    while (!q.isEmpty()) {
                        int node[] = q.remove();

                        for (int k = 0; k < 4; k++) {
                            int row = node[0] + drow[k];
                            int col = node[1] + dcol[k];

                            if (row >= 0 && row < m && col >= 0 && col < n && !vis[row][col]
                                && grid[row][col] == '1') {
                                vis[row][col] = true;
                                q.add(new int[] {row, col});
                            }
                        }
                    }
                }
            }
        }
        return count;
    }
}
