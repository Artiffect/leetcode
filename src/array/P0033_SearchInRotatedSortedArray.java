/*
 * Problem : 33. Search in Rotated Sorted Array (Medium)
 * Link    : https://leetcode.com/problems/search-in-rotated-sorted-array/
 * Date    : 2026-12-04
 * Pattern : Binary Search (Pivot + Standard Binary Search)
 * Time    : O(log n) | Space : O(1)
 * Runtime : 0 ms (Beats 100.00%) | Memory : 43.32 MB (Beats 56.45%)
 * Elapsed : -
 */
package array;

class P0033_SearchInRotatedSortedArray {
    public int search(int[] nums, int target) {
        int n = nums.length;
        int left = 0;
        int right = n - 1;

        // 1단계: 최솟값 위치(pivot) 찾기
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        int pivot = left;

        // 2단계: target이 속할 정렬 구간 선택
        if (target >= nums[pivot] && target <= nums[n - 1]) {
            left = pivot;
            right = n - 1;
        } else {
            left = 0;
            right = pivot - 1;
        }

        // 3단계: 일반 이진 탐색
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }
}
