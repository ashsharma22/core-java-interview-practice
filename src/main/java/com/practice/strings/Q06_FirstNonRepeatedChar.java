package com.practice.strings;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Q__. First Non-Repeated Character (LinkedHashMap)
 *
 * Scenario : Common string question; also used to find the first unique ID in a log
 * Input    : "zswiszwist"   Output: 't'
 * Approach : Count chars in a LinkedHashMap (keeps insertion order), then return the first entry with count 1
 * Key line : if (entry.getValue() == 1) return entry.getKey();
 * Remember : "Linked keeps the line – first with one wins"
 * Time     : O(n)   Space: O(k)  (k = distinct chars)
 */
public class Q06_FirstNonRepeatedChar {

    public static Character firstNonRepeatedChar(String input) {
        if (input == null || input.isEmpty()) {
            return null;
        }

        Map<Character, Integer> freq = new LinkedHashMap<>();   // 🔗 keeps first-seen order

        for (char c : input.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            if (entry.getValue() == 1) {   // ★ KEY LOGIC – map is in insertion order, so first count-1 key is the answer
                return entry.getKey();
            }
        }

        return null; // every char repeats
    }

    public static void main(String[] args) {
        System.out.println(firstNonRepeatedChar("zswiszwist"));  // t
        System.out.println(firstNonRepeatedChar("swiTss"));       // w
        System.out.println(firstNonRepeatedChar("aabbcc"));      // null
        System.out.println(firstNonRepeatedChar(""));            // null
        System.out.println(firstNonRepeatedChar(null));          // null
    }
}