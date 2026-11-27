// src/main/java/com/practice/strings/PalindromeIgnoreCaseSpaces.java
package com.practice.strings;

/**
 * Q<No>. Check if a string is a palindrome (ignoring case and spaces)
 *
 * Scenario : Common string question in SDET rounds; tests two-pointer logic
 * Input    : "Nurses Run"   Output: true
 * Approach : Remove spaces and lower-case the string, then compare
 *            characters from both ends moving inwards.
 * Key line : if (clean.charAt(left) != clean.charAt(right)) return false;
 * Remember : "Clean, then squeeze from both ends"
 * Time     : O(n)   Space: O(n) (cleaned copy of the string)
 */
public class Q02_PalindromeIgnoreCaseSpaces {

    public static boolean isPalindrome(String str) {
        if (str == null) {
            return false;
        }

        // Remove all whitespace and make case uniform
        String clean = str.replaceAll("\\s+", "").toLowerCase();

        int left = 0;
        int right = clean.length() - 1;

        while (left < right) {
            // ★ KEY LOGIC – any mismatch from the two ends means not a palindrome
            if (clean.charAt(left) != clean.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("Nurses Run"));      // true
        System.out.println(isPalindrome("Never Odd Or Even")); // true
        System.out.println(isPalindrome("Hello World"));     // false
        System.out.println(isPalindrome("A"));               // true
        System.out.println(isPalindrome(""));                // true
        System.out.println(isPalindrome(null));              // false
    }
}