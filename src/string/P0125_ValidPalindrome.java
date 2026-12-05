/*
 * Problem : 125. Valid Palindrome (Easy)
 * Link    : https://leetcode.com/problems/valid-palindrome/
 * Date    : 2026-12-05
 * Pattern : Two Pointers
 * Time    : O(n) | Space : O(1)
 * Runtime : 3 ms (Beats 86.60%) | Memory : 43.45 MB (Beats 96.10%)
 * Elapsed : -
 */
package string;

class P0125_ValidPalindrome {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            char leftChar = Character.toLowerCase(s.charAt(left));
            char rightChar = Character.toLowerCase(s.charAt(right));

            if (leftChar != rightChar) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}
