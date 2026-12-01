/*
 * Problem : 242. Valid Anagram (Easy)
 * Link    : https://leetcode.com/problems/valid-anagram/
 * Date    : 2026-12-01
 * Pattern : Frequency Array / HashMap
 * Time    : O(n) | Space : O(1) (소문자 26개 기준, 유니코드 HashMap 시 O(k))
 * Runtime : 6 ms (Beats 53.12%) | Memory : 43.68 MB (Beats 92.05%) [int[26]]
 *           14 ms (Beats 30.52%) | Memory : 46.24 MB (Beats 21.32%) [HashMap]
 * Elapsed : ~9m
 */
package string;

import java.util.HashMap;
import java.util.Map;

class P0242_ValidAnagram {
    // 풀이 1: 영어 소문자 26개 고정 — int[26] 빈도 배열 (오토박싱 없음)
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] count = new int[26];

        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }

        for (int n : count) {
            if (n != 0) {
                return false;
            }
        }

        return true;
    }

    // 풀이 2: Follow-up(유니코드 전체) 대응 — HashMap
    public boolean isAnagramUnicode(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        Map<Character, Integer> map = new HashMap<>();

        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (char c : t.toCharArray()) {
            int cnt = map.getOrDefault(c, 0);
            if (cnt == 0) {
                return false;
            }
            map.put(c, cnt - 1);
        }

        return true;
    }
}
