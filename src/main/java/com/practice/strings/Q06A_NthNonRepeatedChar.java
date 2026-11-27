package com.practice.strings;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Q06A. Find the Nth Non-Repeated Character (LinkedHashMap)
 *
 * Scenario : Follow-up to Q06 – "now find the 2nd / 3rd unique character"
 * Input    : "aabcdeb", n = 2   Output: 'd'
 * Approach : Count chars in a LinkedHashMap, walk entries, count the ones with value 1, return when that count hits n
 * Key line : if (++uniqueCount == n) return entry.getKey();
 * Remember : "Linked keeps the line – count the ones, stop at n"
 * Time     : O(n)   Space: O(k)  (k = distinct chars)
 */
public class Q06A_NthNonRepeatedChar {

    public static Character nthNonRepeatedChar(String input, int n) {
        if (input == null || input.isEmpty() || n <= 0) {
            return null;
        }

        Map<Character, Integer> freq = new LinkedHashMap<>();   // keeps first-seen order

        for (char c : input.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        int uniqueCount = 0;
        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            if (entry.getValue() == 1) {
                uniqueCount++;
                if (uniqueCount == n) {   // ★ KEY LOGIC – nth count-1 key in insertion order is the answer
                    return entry.getKey();
                }
            }
        }

        return null; // fewer than n unique chars
    }

    public static void main(String[] args) {
        // "aabcdeb" → {a=2, b=2, c=1, d=1, e=1}
        System.out.println(nthNonRepeatedChar("aabcdeb", 1));  // c
        System.out.println(nthNonRepeatedChar("aabcdeb", 2));  // d
        System.out.println(nthNonRepeatedChar("aabcdeb", 3));  // e
        System.out.println(nthNonRepeatedChar("aabcdeb", 4));  // null (only 3 unique)
        System.out.println(nthNonRepeatedChar("swiss", 2));    // i
        System.out.println(nthNonRepeatedChar("aabbcc", 1));   // null (no unique)
        System.out.println(nthNonRepeatedChar("abc", 0));      // null (invalid n)
        System.out.println(nthNonRepeatedChar(null, 1));       // null
    }
}