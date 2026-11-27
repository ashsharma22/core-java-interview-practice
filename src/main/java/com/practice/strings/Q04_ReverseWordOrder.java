package com.practice.strings;

/**
 * Q__. Reverse the word order
 *
 * Scenario : Common string question in SDET rounds; tests split(), loops and StringBuilder
 * Input    : "I love Java"   Output: "Java love I"
 * Approach : Trim, split on spaces, then append words from last to first with a single space
 * Key line : for (int i = words.length - 1; i >= 0; i--)
 * Remember : "Trim, split, walk back, join"
 * Time     : O(n)   Space: O(n)
 */
public class Q04_ReverseWordOrder {

    public static String reverseWordOrder(String input) {
        if (input == null || input.trim().isEmpty()) {
            return input;
        }

        String[] words = input.trim().split("\\s+");   // "\\s+" → no empty words from extra spaces
        StringBuilder sb = new StringBuilder();

        for (int i = words.length - 1; i >= 0; i--) {   // ★ KEY LOGIC – walk words from last to first
            sb.append(words[i]);
            if (i != 0) {
                sb.append(" ");                          // space between words, none at the end
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(reverseWordOrder("I love Java"));         // Java love I
        System.out.println(reverseWordOrder("  Hello   World  "));   // World Hello
        System.out.println(reverseWordOrder("Single"));              // Single
        System.out.println(reverseWordOrder(""));                    // (empty)
        System.out.println(reverseWordOrder(null));                  // null
    }
}