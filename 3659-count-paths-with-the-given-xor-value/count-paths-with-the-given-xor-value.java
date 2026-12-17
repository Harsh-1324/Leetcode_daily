
class Solution {
    public int countPathsWithXorValue(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        int MOD = 1000000007;

        int[][][] dp = new int[m][n][16];

        dp[0][0][grid[0][0]] = 1;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                for (int x = 0; x < 16; x++) {

                    int val = dp[i][j][x];

                    if (val == 0) continue;

                    if (i + 1 < m) {
                        int newXor = x ^ grid[i + 1][j];

                        dp[i + 1][j][newXor] =
                            (dp[i + 1][j][newXor] + val) % MOD;
                    }

                    if (j + 1 < n) {
                        int newXor = x ^ grid[i][j + 1];

                        dp[i][j + 1][newXor] =
                            (dp[i][j + 1][newXor] + val) % MOD;
                    }
                }
            }
        }

        return dp[m - 1][n - 1][k];
    }
}