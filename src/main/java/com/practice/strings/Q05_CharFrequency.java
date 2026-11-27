package com.practice.strings;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Q05. Count Character Frequency + Highest Char (LinkedHashMap)
 *
 * Scenario : Common string question; also used to count words or error codes in test logs
 * Input    : "automation"   Output: {a=2, u=1, t=2, o=2, m=1, i=1, n=1}, Highest: a=2
 * Approach : Loop 1 – count each char (old count or 0, plus 1). Loop 2 – go through entrySet, keep the biggest count.
 * Key line : map.put(ch, map.getOrDefault(ch, 0) + 1);
 * Remember : "GET old, ADD one, PUT back, then crown the KING"
 * Time     : O(n)   Space: O(k)  (k = unique chars)
 */
public class Q05_CharFrequency {

    public static Map<Character, Integer> charFrequency(String str) {
        Map<Character, Integer> map = new LinkedHashMap<>();   // 🗂️ keeps first-seen order

        // 🛑 Null/empty check first
        if (str == null || str.isEmpty()) {
            System.out.println("Input is null or empty");
            return map;
        }

        // 🔢 Loop 1: count each char
        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);   // ★ KEY LOGIC – old count (or 0) + 1
        }

        // 🏆 Loop 2: find the highest
        char maxChar = ' ';
        int maxCount = 0;
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxCount) {          // '>' keeps the first one on a tie
                maxCount = entry.getValue();
                maxChar = entry.getKey();
            }
        }
        System.out.println("Highest: " + maxChar + "=" + maxCount);

        return map;
    }

    public static void main(String[] args) {
        System.out.println(charFrequency("automation"));
        // Highest: a=2
        // {a=2, u=1, t=2, o=2, m=1, i=1, n=1}

        System.out.println(charFrequency("aabbbc"));
        // Highest: b=3
        // {a=2, b=3, c=1}

        System.out.println(charFrequency(""));
        // Input is null or empty
        // {}

        System.out.println(charFrequency(null));
        // Input is null or empty
        // {}
    }
}
