# LeetCode — Blind 75 (Java)

Java로 진행하는 **Blind 75** 알고리즘 풀이 아카이브입니다.

- **진도**: `12 / 75` (16.0%)
- **언어**: Java
- **구조**: `src/{category}/P{번호}_{문제명}.java` (각 파일 상단에 복잡도·제출 결과·패턴 기록)

## 카테고리별 진도

| # | 카테고리 | 진도 |
|---|---|---|
| 1 | Array | 9 / 10 |
| 2 | Binary | 0 / 5 |
| 3 | Dynamic Programming | 0 / 11 |
| 4 | Graph | 0 / 8 |
| 5 | Interval | 0 / 5 |
| 6 | Linked List | 0 / 6 |
| 7 | Matrix | 0 / 4 |
| 8 | String | 3 / 10 |
| 9 | Tree | 0 / 14 |
| 10 | Heap | 0 / 2 |
| | **합계** | **12 / 75** |

## 풀이 기록

| # | 문제 | 카테고리 | 난이도 | 패턴 | 시간 / 공간 | Runtime / Memory | 코드 |
|---|---|---|---|---|---|---|---|
| 1 | [Two Sum](https://leetcode.com/problems/two-sum/) | Array | Easy | HashMap | `O(n)` / `O(n)` | 3 ms (59.79%) / 46.76 MB (53.04%) | [Java](src/array/P0001_TwoSum.java) |
| 121 | [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Array | Easy | Greedy | `O(n)` / `O(1)` | 2 ms (50.77%) / 94.25 MB (42.26%) | [Java](src/array/P0121_BestTimeToBuyAndSellStock.java) |
| 217 | [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) | Array | Easy | HashSet | `O(n)` / `O(n)` | 14 ms (91.78%) / 108.22 MB (29.47%) | [Java](src/array/P0217_ContainsDuplicate.java) |
| 238 | [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | Array | Medium | Prefix/Suffix | `O(n)` / `O(1)` | 2 ms (93.69%) / 71.32 MB (64.61%) | [Java](src/array/P0238_ProductOfArrayExceptSelf.java) |
| 53 | [Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | Array | Medium | Kadane's DP | `O(n)` / `O(1)` | 1 ms (100.00%) / 76.65 MB (78.33%) | [Java](src/array/P0053_MaximumSubarray.java) |
| 152 | [Maximum Product Subarray](https://leetcode.com/problems/maximum-product-subarray/) | Array | Medium | DP (Max/Min) | `O(n)` / `O(1)` | 2 ms (80.85%) / 46.98 MB (41.71%) | [Java](src/array/P0152_MaximumProductSubarray.java) |
| 153 | [Find Minimum in Rotated Sorted Array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/) | Array | Medium | Binary Search | `O(log n)` / `O(1)` | 0 ms (100.00%) / 43.72 MB (20.48%) | [Java](src/array/P0153_FindMinimumInRotatedSortedArray.java) |
| 242 | [Valid Anagram](https://leetcode.com/problems/valid-anagram/) | String | Easy | Frequency Array / HashMap | `O(n)` / `O(1)` | 6 ms (53.12%) / 43.68 MB (92.05%) | [Java](src/string/P0242_ValidAnagram.java) |
| 33 | [Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) | Array | Medium | Binary Search | `O(log n)` / `O(1)` | 0 ms (100.00%) / 43.32 MB (56.45%) | [Java](src/array/P0033_SearchInRotatedSortedArray.java) |
| 20 | [Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) | String | Easy | Stack (ArrayDeque) | `O(n)` / `O(n)` | 3 ms (93.84%) / 42.89 MB (54.54%) | [Java](src/string/P0020_ValidParentheses.java) |
| 125 | [Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) | String | Easy | Two Pointers | `O(n)` / `O(1)` | 3 ms (86.60%) / 43.45 MB (96.10%) | [Java](src/string/P0125_ValidPalindrome.java) |
| 11 | [Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | Array | Medium | Two Pointers | `O(n)` / `O(1)` | 2 ms (99.64%) / 76.79 MB (73.37%) | [Java](src/array/P0011_ContainerWithMostWater.java) |
