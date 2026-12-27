
class Solution {
    public int compareVersion(String version1, String version2) {

        int i = 0, j = 0;

        while (i < version1.length() || j < version2.length()) {

            int num1 = 0;
            int num2 = 0;

            // Extract revision from version1
            while (i < version1.length() && version1.charAt(i) != '.') {
                num1 = num1 * 10 + (version1.charAt(i) - '0');
                i++;
            }

            // Extract revision from version2
            while (j < version2.length() && version2.charAt(j) != '.') {
                num2 = num2 * 10 + (version2.charAt(j) - '0');
                j++;
            }

            // Compare revisions
            if (num1 < num2) {
                return -1;
            }

            if (num1 > num2) {
                return 1;
            }

            // Skip dots
            i++;
            j++;
        }

        return 0;
    }
}
