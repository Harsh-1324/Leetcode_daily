
class Solution {
    public int findMinimumTime(List<Integer> strength, int k) {
        int n = strength.size();
        int total = 1 << n;

        int[] dp = new int[total];
        Arrays.fill(dp, Integer.MAX_VALUE);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {
            int broken = Integer.bitCount(mask);
            int x = 1 + broken * k;

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0) {
                    int time = (strength.get(i) + x - 1) / x;

                    int nextMask = mask | (1 << i);

                    dp[nextMask] = Math.min(
                        dp[nextMask],
                        dp[mask] + time
                    );
                }
            }
        }

        return dp[total - 1];
    }
}
