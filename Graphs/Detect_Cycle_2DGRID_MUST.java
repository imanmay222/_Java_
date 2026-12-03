class Solution {

    //concept : before calling the DFS check this conditions : 
    // 1. is the next cell has same character as present cell.
    // 2. If yes, then check whether it is parent . if parent then no need to traverse or call DFS
    // 3. if not parent and still visited then : obviusoly it's a cycle.
    // 4. else not visited and not parent : call the DFS . 
    public boolean dfs(char[][] grid, boolean[][] vis,int row, int col,int par_row, int par_col) {
        vis[row][col] = true;
        // DOWN
        if (row + 1 < grid.length && grid[row][col] == grid[row + 1][col] && !(row + 1 == par_row && col == par_col)) {
            if (vis[row + 1][col]) {
                return true;
            }
            if (dfs(grid, vis, row + 1, col, row, col)) {
                return true;
            }
        }

        // UP
        if (row - 1 >= 0 && grid[row][col] == grid[row - 1][col] && !(row - 1 == par_row && col == par_col)) {
            if (vis[row - 1][col]) {
                return true;
            }
            if (dfs(grid, vis, row - 1, col, row, col)) {
                return true;
            }
        }

        // RIGHT
        if (col + 1 < grid[0].length && grid[row][col] == grid[row][col + 1] && !(row == par_row && col + 1 == par_col)) {
            if (vis[row][col + 1]) {
                return true;
            }
            if (dfs(grid, vis, row, col + 1, row, col)) {
                return true;
            }
        }

        // LEFT
        if (col - 1 >= 0 && grid[row][col] == grid[row][col - 1] && !(row == par_row && col - 1 == par_col)) {
            if (vis[row][col - 1]) {
                return true;
            }
            if (dfs(grid, vis, row, col - 1, row, col)) {
                return true;
            }
        }
        return false;
    }


    public boolean containsCycle(char[][] grid) {
        boolean[][] vis = new boolean[grid.length][grid[0].length];
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {

                if (!vis[i][j]) {
                    if (dfs(grid, vis, i, j, -1, -1)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
