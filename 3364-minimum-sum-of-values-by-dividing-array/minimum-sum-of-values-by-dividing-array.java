
import java.util.*;

class Solution {

    private static final int INF = Integer.MAX_VALUE / 2;
    private Map<Long, Integer> memo = new HashMap<>();

    public int minimumValueSum(int[] nums, int[] andValues) {

        int n = nums.length;
        int m = andValues.length;

        memo.clear();

        int ans = solve(0, 0, (1 << 17) - 1, nums, andValues);

        return ans >= INF ? -1 : ans;
    }

    private int solve(int i, int j, int currentAnd,
                      int[] nums, int[] andValues) {

        if (j == andValues.length) {
            return i == nums.length ? 0 : INF;
        }

        if (i == nums.length) {
            return INF;
        }

        long key = (((long) i * andValues.length + j) << 17)
                   | currentAnd;

        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        int newAnd = currentAnd & nums[i];
        int target = andValues[j];

        if ((newAnd & target) != target) {
            memo.put(key, INF);
            return INF;
        }

        int ans = INF;

        // Continue the current subarray
        int next = solve(i + 1, j, newAnd, nums, andValues);

        ans = Math.min(ans, next);

        // End current subarray if AND matches
        if (newAnd == target) {

            int remaining = solve(
                i + 1, j + 1, (1 << 17) - 1,
                nums, andValues
            );

            if (remaining < INF) {
                ans = Math.min(ans, nums[i] + remaining);
            }
        }

        memo.put(key, ans);

        return ans;
    }
}
