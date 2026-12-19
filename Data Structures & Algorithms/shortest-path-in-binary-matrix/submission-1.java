class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        //naive [0, 0] and [n-1, n-1] of 1 return -1;
        var r = grid.length;
        var c = grid[0].length;
        boolean[][] visited = new boolean[c][r];
        int[][] directions =  {
            {1, 1}, {-1, -1}, {1, -1}, {-1, 1},
            {0, 1}, {0, -1}, {1, 0}, {-1, 0}
        };
        
        if (grid[0][0] == 1 || grid[r - 1][c - 1] == 1) 
            return -1;
        //BFS 
        var queue = new LinkedList<int[]>();
        //enque r,c len
        queue.offer(new int[] {0, 0, 1});
        visited[0][0] = true;
        
        while (!queue.isEmpty()) {
            // and only continue to the cells that are not 1
            var point = queue.poll();
            if (point[0] == r - 1 && point[1] == c - 1) {
                return point[2];
            }

            //check all 8 direcrions and boundaries
            for (int[] dir: directions) {
                int nr = point[0] + dir[0];
                int nc = point[1] + dir[1]; 
                int nl = point[2] + 1;
                
                if (nr >= 0 && nr < r &&
                        nc >= 0 && nc < c &&
                        grid[nr][nc] != 1 && visited[nr][nc] == false
                    ) {
                        queue.offer(new int[] {nr, nc, nl});
                        visited[nr][nc] = true;
                    }
            }
        }

        return -1;
    }
}