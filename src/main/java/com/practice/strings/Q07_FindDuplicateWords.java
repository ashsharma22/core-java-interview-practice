package com.practice.strings;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Q07. Find Duplicate Words in a Sentence
 *
 * Scenario : Common string question in SDET interviews; also used to find repeated values in logs or test data.
 * Input    : "My test is my test"   Output: my=2, test=2
 * Approach : Trim, lowercase, split on spaces, count each word in a LinkedHashMap, then print words with count > 1.
 * Key line : map.put(word, map.getOrDefault(word, 0) + 1);
 * Remember : "Split, count, filter"
 * Time     : O(n)   Space: O(n)
 */
public class Q07_FindDuplicateWords {

    public static void findDuplicateWords(String input) {
        if (input == null || input.trim().isEmpty()) {
            System.out.println("No input");
            return;
        }

        String[] words = input.trim().toLowerCase().split("\\s+");   // trim stops an empty first word
        Map<String, Integer> map = new LinkedHashMap<>();             // keeps sentence order

        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);             // ★ KEY LOGIC – 0 if new, else old count + 1
        }

        boolean found = false;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + "=" + entry.getValue());
                found = true;
            }
        }
        if (!found) System.out.println("No duplicates");
    }

    public static void main(String[] args) {
        findDuplicateWords("My test is my test");   // my=2, test=2
        findDuplicateWords("  java  is java ");     // java=2
        findDuplicateWords("java is fun");          // No duplicates
        findDuplicateWords("   ");                  // No input
        findDuplicateWords(null);                   // No input
    }
}