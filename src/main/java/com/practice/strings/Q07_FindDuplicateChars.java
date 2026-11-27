package com.practice.strings;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Q06. Find Duplicate Characters
 *
 * Scenario : Common string question in SDET interviews; also used to validate repeated values in test data.
 * Input    : "programming"   Output: r=2, g=2, m=2
 * Approach : Count each char in a LinkedHashMap, then print entries with count > 1.
 * Key line : map.put(ch, map.getOrDefault(ch, 0) + 1);
 * Remember : "Count first, filter later"
 * Time     : O(n)   Space: O(n)
 */
public class Q07_FindDuplicateChars {

    public static void findDuplicateChars(String str) {
        if (str == null || str.isEmpty()) {
            System.out.println("No input");
            return;
        }

        Map<Character, Integer> map = new LinkedHashMap<>();   // keeps input order

        for (char ch : str.toLowerCase().toCharArray()) {
            if (ch == ' ') continue;                            // ignore spaces
            map.put(ch, map.getOrDefault(ch, 0) + 1);           // ★ KEY LOGIC – 0 if new, else old count + 1
        }

        boolean found = false;
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + "=" + entry.getValue());
                found = true;
            }
        }
        if (!found) System.out.println("No duplicates");
    }

    public static void main(String[] args) {
        findDuplicateChars("programming");   // r=2, g=2, m=2
        findDuplicateChars("Java Selenium");  // a=2, e=2
        findDuplicateChars("abc");            // No duplicates
        findDuplicateChars("");               // No input
        findDuplicateChars(null);             // No input
    }
}