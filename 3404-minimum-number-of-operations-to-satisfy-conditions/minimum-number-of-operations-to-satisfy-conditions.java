
class Solution {
    public int minimumOperations(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[][] freq = new int[n][10];

        // Count frequency of each digit in every column
        for (int j = 0; j < n; j++) {
            for (int i = 0; i < m; i++) {
                freq[j][grid[i][j]]++;
            }
        }

        int[][] dp = new int[n][10];

        // Initialize first column
        for (int d = 0; d < 10; d++) {
            dp[0][d] = m - freq[0][d];
        }

        // Process remaining columns
        for (int j = 1; j < n; j++) {

            for (int d = 0; d < 10; d++) {

                int min = Integer.MAX_VALUE;

                for (int prev = 0; prev < 10; prev++) {

                    if (prev != d) {
                        min = Math.min(min, dp[j - 1][prev]);
                    }
                }

                dp[j][d] = min + (m - freq[j][d]);
            }
        }

        int ans = Integer.MAX_VALUE;

        for (int d = 0; d < 10; d++) {
            ans = Math.min(ans, dp[n - 1][d]);
        }

        return ans;
    }
}
