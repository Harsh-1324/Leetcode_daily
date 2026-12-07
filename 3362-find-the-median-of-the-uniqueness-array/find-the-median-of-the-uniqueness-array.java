
class Solution {
    public int medianOfUniquenessArray(int[] nums) {
        int n = nums.length;

        long total = (long) n * (n + 1) / 2;
        long target = (total + 1) / 2;

        int low = 1;
        int high = n;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (countAtMost(nums, mid) >= target) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    private long countAtMost(int[] nums, int k) {
        int[] freq = new int[100001];

        int left = 0;
        int distinct = 0;
        long count = 0;

        for (int right = 0; right < nums.length; right++) {

            if (freq[nums[right]] == 0) {
                distinct++;
            }

            freq[nums[right]]++;

            while (distinct > k) {
                freq[nums[left]]--;

                if (freq[nums[left]] == 0) {
                    distinct--;
                }

                left++;
            }

            count += right - left + 1;
        }

        return count;
    }
}
