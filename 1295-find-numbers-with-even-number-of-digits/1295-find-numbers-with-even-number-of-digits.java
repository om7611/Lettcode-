
class Solution {
    public int findNumbers(int[] nums) {

        int result = 0;

        // Traverse the array
        for (int i = 0; i < nums.length; i++) {

            int num = nums[i];
            int count = 0;

            // Count the digits
            while (num > 0) {
                count++;
                num = num / 10;
            }

            // Check whether digit count is even
            if (count % 2 == 0) {
                result++;
            }
        }

        return result;
    }
}
