class Solution {
    private static int[][] DIRECTIONS = new int[][] {
            {0, 1}, {0, -1}, {-1, 0}, {1, 0}
    };
    public int maxAreaOfIsland(int[][] grid) {
        int r = grid.length;
        int c = grid[0].length;
        int max = 0;

        //for every cell run bfs...
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                var cell = new int[] {i, j};
                // at the end of each bfs we compare with the prev largest....
                max = Math.max(max, bfs(grid, cell));
            }
        }

        return max;
    }

    // during bfs we coult the number of cells we've visited and mark it water....
    private int bfs(int[][] grid, int[] point) {
        var r = point[0];
        var c = point[1];
        var rs = grid.length;
        var cs = grid[0].length;
        var cell = grid[r][c];
        var queue = new LinkedList<int[]>();

        if (cell == 0) return 0;

        //main logic
        int res = 0;
        queue.offer(new int[] {r, c});

        while(!queue.isEmpty()) {
            var item = queue.poll();
            var ro = item[0];
            var co = item[1];
            if (grid[ro][co] != 0) {
                res++;
                grid[ro][co] = 0;
                for (int[] dir: DIRECTIONS) {
                    var nro = ro + dir[0];
                    var nco = co + dir[1];
                    if (nro >= 0 && nro < rs && nco >= 0 && nco < cs) {
                        queue.offer(new int[]{ nro, nco});
                    }
                }
            }
        }

        return res;
    }
}
