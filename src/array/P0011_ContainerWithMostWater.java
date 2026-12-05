/*
 * Problem : 11. Container With Most Water (Medium)
 * Link    : https://leetcode.com/problems/container-with-most-water/
 * Date    : 2026-12-05
 * Pattern : Two Pointers (Greedy + Height Skip)
 * Time    : O(n) | Space : O(1)
 * Runtime : 2 ms (Beats 99.64%) | Memory : 76.79 MB (Beats 73.37%)
 * Elapsed : -
 */
package array;

class P0011_ContainerWithMostWater {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int max = 0;

        while (left < right) {
            int h = Math.min(height[left], height[right]);
            int cur = (right - left) * h;

            if (max < cur) {
                max = cur;
            }

            while (left < right && height[left] <= h) {
                left++;
            }
            while (left < right && height[right] <= h) {
                right--;
            }
        }

        return max;
    }
}
