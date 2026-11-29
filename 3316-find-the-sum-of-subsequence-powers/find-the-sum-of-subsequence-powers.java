
import java.util.*;

class Solution {
    static final int MOD = 1_000_000_007;

    public int sumOfPowers(int[] nums, int k) {
        Arrays.sort(nums);

        Set<Integer> differences = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                differences.add(nums[j] - nums[i]);
            }
        }

        long ans = 0;

        for (int d : differences) {
            if (d == 0) continue;

            long count1 = count(nums, k, d);
            long count2 = count(nums, k, d + 1);

            long exact = (count1 - count2 + MOD) % MOD;

            ans = (ans + exact * d) % MOD;
        }

        return (int) ans;
    }

    private long count(int[] nums, int k, int diff) {
        int n = nums.length;

        long[][] dp = new long[n][k + 1];

        for (int i = 0; i < n; i++) {
            dp[i][1] = 1;
        }

        for (int len = 2; len <= k; len++) {
            long[] prefix = new long[n + 1];

            for (int i = 0; i < n; i++) {
                prefix[i + 1] =
                    (prefix[i] + dp[i][len - 1]) % MOD;
            }

            for (int i = 0; i < n; i++) {
                int target = nums[i] - diff;

                int left = 0;
                int right = i;

                while (left < right) {
                    int mid = left + (right - left) / 2;

                    if (nums[mid] <= target) {
                        left = mid + 1;
                    } else {
                        right = mid;
                    }
                }

                dp[i][len] = prefix[left];
            }
        }

        long total = 0;

        for (int i = 0; i < n; i++) {
            total = (total + dp[i][k]) % MOD;
        }

        return total;
    }
}
