class Solution {
    public int orangesRotting(int[][] grid) {
        //count total fruits
        var r = grid.length;
        var c = grid[0].length;
        var countRotten = 0;
        var countFresh = 0;
        var directions = new int[][] {{0, 1}, {0, -1}, {-1, 0}, {1, 0}};

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (grid[i][j] == 1) {
                    countFresh++;
                } else if (grid[i][j] == 2) {
                    countRotten++;
                }
            }
        }
        var total = countRotten + countFresh;
        if (countFresh == 0) return 0;
        //iterate until stabilizes (no changes per iteration)
        var changes = false;
        var rounds = 0;
        do {
            changes = false;
            for (int i = 0; i < r; i++) {
                for (int j = 0; j < c; j++) {
                    if (grid[i][j] == 1) {
                        for (int[] dir: directions) {
                            int nr = i + dir[0];
                            int nc = j + dir[1];
                            if (nr >=0 && nr < r && nc >=0 && nc < c && grid[nr][nc] == 2) {
                                grid[i][j] = 3;
                                countRotten++;
                                changes = true;
                                break;
                            }
                        }
                    }
                }
            }
            if (changes) {
                for (int i = 0; i < r; i++) {
                    for (int j = 0; j < c; j++) {
                        if (grid[i][j] == 3) grid[i][j] = 2;
                    }
                }
                rounds++;
            }
        } while (changes);

        // keep saving COUNT rotten veggies + TIME
        //compare COUNT vs total - COUNT / -1
        return countRotten == total ? rounds : -1;
    }
}
