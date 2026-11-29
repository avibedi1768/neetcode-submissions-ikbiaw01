class Solution {
    char grid[][];
    int n;
    List<List<String>> ans;

    public List<List<String>> solveNQueens(int n) {
        this.n = n;
        grid = new char[n][n];
        ans = new ArrayList<>();

        for (char[] p : grid) Arrays.fill(p, '.');

        func(grid, 0);

        return ans;
    }

    void func(char[][] grid, int col) {
        if (col == n) {
            // add to list
            // for (char p[] : grid) System.out.print(Arrays.toString(p) + " ");
            // System.out.println();

            // add to list

            List<String> al = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                String s = new String(grid[i]);

                al.add(s);
            }
            ans.add(al);

        } else {
            // pick row, if possible
            for (int i = 0; i < n; i++) {
                if (possible(i, col)) {
                    grid[i][col] = 'Q';
                    func(grid, col + 1);

                    // backtrack
                    grid[i][col] = '.';
                }
            }
        }
    }

    boolean possible(int row, int col) {
        // left
        for (int j = 0; j < col; j++)
            if (grid[row][j] == 'Q')
                return false;

        // top-left
        int i = row, j = col;
        while (i >= 0 && j >= 0)
            if (grid[i--][j--] == 'Q')
                return false;

        // bottom-left
        i = row;
        j = col;
        while (i < n && j >= 0)
            if (grid[i++][j--] == 'Q')
                return false;

        return true;
    }
}
