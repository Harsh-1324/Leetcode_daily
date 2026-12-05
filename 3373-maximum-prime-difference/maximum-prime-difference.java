
class Solution {
    public int maximumPrimeDifference(int[] nums) {

        int first = -1;
        int last = -1;

        for (int i = 0; i < nums.length; i++) {

            if (isPrime(nums[i])) {

                if (first == -1) {
                    first = i;
                }

                last = i;
            }
        }

        return last - first;
    }

    private boolean isPrime(int num) {

        if (num < 2) {
            return false;
        }

        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                return false;
            }
        }

        return true;
    }
}
