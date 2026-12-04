/*
 * Problem : 20. Valid Parentheses (Easy)
 * Link    : https://leetcode.com/problems/valid-parentheses/
 * Date    : 2026-12-04
 * Pattern : Stack (ArrayDeque)
 * Time    : O(n) | Space : O(n)
 * Runtime : 3 ms (Beats 93.84%) | Memory : 42.89 MB (Beats 54.54%)
 * Elapsed : -
 */
package string;

import java.util.ArrayDeque;
import java.util.Deque;

class P0020_ValidParentheses {
    public boolean isValid(String s) {
        if (s.length() % 2 != 0) {
            return false;
        }

        Deque<Character> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            if (c == '(') {
                stack.push(')');
            } else if (c == '{') {
                stack.push('}');
            } else if (c == '[') {
                stack.push(']');
            } else if (stack.isEmpty() || stack.pop() != c) {
                return false;
            }
        }

        return stack.isEmpty();
    }
}
