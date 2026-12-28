class Solution {
    // exsctly 1 way to get to every top row cell, and every left col cell...
    // at each cell [i, j] = [i - 1, j] + [i, j - 1]
    public int uniquePaths(int m, int n) {
        int[][] map = new int[m][n];
        int[] prev = new int[n];
        int[] curr = new int[n];

        for (int j = 0; j < n; j++) {
            prev[j] = 1;
            curr[j] = 1;
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                curr[j] = curr[j - 1] + prev[j];
            }

            prev = curr;
        }

        return curr[n - 1];
    }
}