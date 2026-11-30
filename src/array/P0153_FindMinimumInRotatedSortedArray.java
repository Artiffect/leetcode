/*
 * Problem : 153. Find Minimum in Rotated Sorted Array (Medium)
 * Link    : https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/
 * Date    : 2026-11-30
 * Pattern : Binary Search
 * Time    : O(log n) | Space : O(1)
 * Runtime : 0 ms (Beats 100.00%) | Memory : 43.72 MB (Beats 20.48%)
 * Elapsed : -
 */
package array;

class P0153_FindMinimumInRotatedSortedArray {
    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return nums[left];
    }
}
