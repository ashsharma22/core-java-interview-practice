package com.practice.strings;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Q10. Remove duplicate characters, keep the order
 *
 * Scenario : Common string question; also used to clean test data or IDs
 * Input    : "programming"   Output: "progamin"
 * Approach : Count chars in a LinkedHashMap (keeps order, keys unique); print every key.
 * Key line : for (char key : map.keySet()) System.out.print(key);
 * Remember : "Map remembers, keys are unique – print the keys"
 * Time     : O(n)   Space: O(n)
 */
public class Q010_RemoveDuplicateChars {

    // 🅰️ Approach A – keySet()
    public static void removeDupKeySet(String input) {
        if (input == null || input.isEmpty()) {                   // 🛑 null/empty check
            System.out.println("String is null or empty");
            return;                                               // ⛔ stop here
        }

        Map<Character, Integer> map = new LinkedHashMap<>();      // 📦 keeps insertion order
        for (char ch : input.toLowerCase().toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);             // 🔢 ch, not "ch"
        }

        for (char key : map.keySet()) {                           // ★ KEY LOGIC – keys are unique and in order
            System.out.print(key);
        }
        System.out.println();
    }

    /**
     * Approach B : Same LinkedHashMap; loop entrySet() and print only getKey().
     * Key line   : System.out.print(entry.getKey());
     * Remember   : "Entry = key + value; take the key, ignore the value"
     * Time       : O(n)   Space: O(n)
     */
    // 🅱️ Approach B – entrySet()
    public static void removeDupEntrySet(String input) {
        if (input == null || input.isEmpty()) {                   // 🛑 null/empty check
            System.out.println("String is null or empty");
            return;
        }

        Map<Character, Integer> map = new LinkedHashMap<>();      // 📦 keeps insertion order
        for (char ch : input.toLowerCase().toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {  // 🔁 key + value pairs
            System.out.print(entry.getKey());                         // ★ KEY LOGIC – print the key, ignore the count
        }
        System.out.println();
    }

    public static void main(String[] args) {
        removeDupKeySet("programming");     // progamin
        removeDupKeySet("Ashwani");         // ashwni
        removeDupKeySet(null);              // String is null or empty

        removeDupEntrySet("programming");   // progamin
        removeDupEntrySet("Ashwani");       // ashwni
        removeDupEntrySet("");              // String is null or empty
    }
}