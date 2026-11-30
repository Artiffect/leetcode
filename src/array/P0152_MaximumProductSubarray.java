/*
 * Problem : 152. Maximum Product Subarray (Medium)
 * Link    : https://leetcode.com/problems/maximum-product-subarray/
 * Date    : 2026-11-30
 * Pattern : DP (Max/Min Product Tracking)
 * Time    : O(n) | Space : O(1)
 * Runtime : 2 ms (Beats 80.85%) | Memory : 46.98 MB (Beats 41.71%)
 * Elapsed : -
 */
package array;

class P0152_MaximumProductSubarray {
    public int maxProduct(int[] nums) {
        int answer = nums[0];
        int maxProd = nums[0];
        int minProd = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int num = nums[i];
            int p1 = maxProd * num;
            int p2 = minProd * num;

            maxProd = Math.max(num, Math.max(p1, p2));
            minProd = Math.min(num, Math.min(p1, p2));
            answer = Math.max(answer, maxProd);
        }

        return answer;
    }
}
