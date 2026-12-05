
import java.util.*;

class Solution {
    public long numberOfSubarrays(int[] nums) {

        long ans = 0;
        Stack<int[]> st = new Stack<>();

        for (int num : nums) {

            while (!st.isEmpty() && st.peek()[0] < num) {
                st.pop();
            }

            if (!st.isEmpty() && st.peek()[0] == num) {
                st.peek()[1]++;
                ans += st.peek()[1];
            } else {
                st.push(new int[]{num, 1});
                ans++;
            }
        }

        return ans;
    }
}
