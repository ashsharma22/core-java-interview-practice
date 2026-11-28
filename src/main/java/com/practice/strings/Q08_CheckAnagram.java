package com.practice.strings;

import java.util.Arrays;

/**
 * Q08. Check if two strings are anagrams
 *
 * Scenario : Common string question; also used to group words with the same letters
 * Input    : "listen", "silent"   Output: true
 * Approach : Sort both char arrays; if the sorted arrays are equal, the strings are anagrams.
 * Key line : return Arrays.equals(a, b);
 * Remember : "Sort both, same line-up = anagram"
 * Time     : O(n log n)   Space: O(n)
 */
public class Q08_CheckAnagram {

    public static boolean isAnagram(String s1, String s2) {
        if (s1 == null || s2 == null) return false;          // 🛑 null check
        if (s1.length() != s2.length()) return false;        // ⚡ quick reject

        char[] a = s1.toLowerCase().toCharArray();           // 🔡 case-insensitive
        char[] b = s2.toLowerCase().toCharArray();

        Arrays.sort(a);                                      // 🔃 sort both
        Arrays.sort(b);

        return Arrays.equals(a, b);                          // ★ KEY LOGIC – same sorted letters = anagram
    }

    public static void main(String[] args) {
        System.out.println(isAnagram("listen", "silent"));   // true
        System.out.println(isAnagram("Race", "care"));       // true
        System.out.println(isAnagram("hello", "world"));     // false
        System.out.println(isAnagram("abc", "abcd"));        // false
        System.out.println(isAnagram(null, "abc"));          // false
    }
}