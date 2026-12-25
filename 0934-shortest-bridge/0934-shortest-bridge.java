class Solution {
    public int shortestBridge(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        boolean[][] visited = new boolean[m][n];

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        Queue<int[]> q = new LinkedList<>();
        boolean found = false;
        for (int i = 0; i < m; i++) {
            if (found) break;
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1 && !visited[i][j]) {
                    dfs(grid, visited, q, i, j, dr, dc);
                    found = true;
                    break;
                }
            }
        }
        int steps = 0;

        while (!q.isEmpty()) {
            int size = q.size();
            for (int k = 0; k < size; k++) {

                int[] curr = q.poll();

                int r = curr[0];
                int c = curr[1];

                for (int d = 0; d < 4; d++) {

                    int nr = r + dr[d];
                    int nc = c + dc[d];

                    if (nr < 0 || nc < 0 ||
                        nr >= m || nc >= n ||
                        visited[nr][nc]) {
                        continue;
                    }
                    if (grid[nr][nc] == 1) {
                        return steps;
                    }
                    visited[nr][nc] = true;
                    q.offer(new int[]{nr, nc});
                }
            }
            steps++;
        }
        return -1;
    }
    public void dfs(int[][] grid, boolean[][] visited,
                    Queue<int[]> q, int r, int c,
                    int[] dr, int[] dc) {

        if (r < 0 || c < 0 ||
            r >= grid.length || c >= grid[0].length ||
            visited[r][c] || grid[r][c] == 0) {
            return;
        }
        visited[r][c] = true;
        q.offer(new int[]{r, c});

        for (int d = 0; d < 4; d++) {
            dfs(grid, visited, q,
                r + dr[d], c + dc[d], dr, dc);
        }
    }
}