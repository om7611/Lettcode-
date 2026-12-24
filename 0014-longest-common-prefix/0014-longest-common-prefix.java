
class Solution {
    public String longestCommonPrefix(String[] strs) {

        // Take the first string as reference
        String first = strs[0];

        // Iterate through each character of the first string
        for (int i = 0; i < first.length(); i++) {

            // Compare with all other strings
            for (int j = 1; j < strs.length; j++) {

                // Check length and character mismatch
                if (i >= strs[j].length() ||
                    first.charAt(i) != strs[j].charAt(i)) {

                    return first.substring(0, i);
                }
            }
        }

        return first;
    }
}
