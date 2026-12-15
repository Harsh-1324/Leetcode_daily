
class Solution {

    private int[] zFunction(int[] nums, int start) {
        int len = nums.length - start;
        int[] z = new int[len];

        int left = 0, right = 0;

        for (int i = 1; i < len; i++) {
            if (i <= right) {
                z[i] = Math.min(right - i + 1, z[i - left]);
            }

            while (i + z[i] < len &&
                   nums[start + z[i]] == nums[start + i + z[i]]) {
                z[i]++;
            }

            if (i + z[i] - 1 > right) {
                left = i;
                right = i + z[i] - 1;
            }
        }

        return z;
    }

    public int beautifulSplits(int[] nums) {
        int n = nums.length;
        int[] prefixZ = zFunction(nums, 0);

        int ans = 0;

        for (int i = 1; i < n - 1; i++) {

            int[] suffixZ = zFunction(nums, i);

            for (int j = i + 1; j < n; j++) {

                int len = j - i;

                // Condition 1: nums1 is a prefix of nums2
                boolean first = (len >= i && prefixZ[i] >= i);

                // Condition 2: nums2 is a prefix of nums3
                boolean second = (suffixZ[len] >= len);

                if (first || second) {
                    ans++;
                }
            }
        }

        return ans;
    }
}
