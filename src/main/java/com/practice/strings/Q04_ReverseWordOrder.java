package com.practice.strings;

/**
 * Q04. Reverse the word order
 *
 * Scenario : Common string question in SDET rounds; tests split(), loops, StringBuilder and two pointers
 * Input    : "I love Java"   Output: "Java love I"
 * Approach : A) Trim, split on spaces, append words from last to first
 *            B) Trim, split, swap words from both ends with two pointers, then join
 * Key line : A) for (int i = words.length - 1; i >= 0; i--)
 *            B) while (left < right) { swap words[left++] and words[right--] }
 * Remember : A) "Trim, split, walk back, join"
 *            B) "Point both ends, swap, squeeze, join"
 * Time     : O(n)   Space: O(n)
 */
public class Q04_ReverseWordOrder {

    // 🅰️ Approach A: split + loop backwards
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

    // 🅱️ Approach B: two-pointer swap
    public static String reverseWordOrderTwoPointer(String input) {
        if (input == null || input.trim().isEmpty()) {
            return input;
        }

        String[] words = input.trim().split("\\s+");
        int left = 0, right = words.length - 1;         // pointers at both ends

        while (left < right) {                           // ★ KEY LOGIC – swap ends, move inward
            String temp = words[left];
            words[left++] = words[right];
            words[right--] = temp;
        }
        return String.join(" ", words);                  // rebuild with single spaces
    }

    public static void main(String[] args) {
        System.out.println("--- Approach A: split + loop backwards ---");
        System.out.println(reverseWordOrder("I love Java"));         // Java love I
        System.out.println(reverseWordOrder("  Hello   World  "));   // World Hello
        System.out.println(reverseWordOrder("Single"));              // Single
        System.out.println(reverseWordOrder(""));                    // (empty)
        System.out.println(reverseWordOrder(null));                  // null

        System.out.println("--- Approach B: two-pointer swap ---");
        System.out.println(reverseWordOrderTwoPointer("I love Java"));         // Java love I
        System.out.println(reverseWordOrderTwoPointer("  Hello   World  "));   // World Hello
        System.out.println(reverseWordOrderTwoPointer("Single"));              // Single
        System.out.println(reverseWordOrderTwoPointer(""));                    // (empty)
        System.out.println(reverseWordOrderTwoPointer(null));                  // null
    }
}