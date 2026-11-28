package com.practice.strings;

/**
 * Q11. Remove all whitespace (without replaceAll)
 *
 * Scenario : Cleaning user input, or comparing strings while ignoring spaces
 * Input    : "My Name is Ashwani."   Output: "MyNameisAshwani."
 * Approach : Loop over each char; append it to a StringBuilder only if it is not whitespace.
 * Key line : if (!Character.isWhitespace(ch)) sb.append(ch);
 * Remember : "Skip the space, keep the rest"
 * Time     : O(n)   Space: O(n)
 */
public class Q011_RemoveWhitespace {

    public static String removeWhitespace(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }

        StringBuilder sb = new StringBuilder();
        for (char ch : input.toCharArray()) {
            if (!Character.isWhitespace(ch)) {   // ★ KEY LOGIC – keep only non-whitespace (space, \t, \n)
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(removeWhitespace("My Name is Ashwani."));   // MyNameisAshwani.
        System.out.println(removeWhitespace("  Java  is fun "));       // Javaisfun
        System.out.println(removeWhitespace("a\tb\nc"));               // abc
        System.out.println(removeWhitespace("   "));                   // (empty string)
        System.out.println(removeWhitespace(null));                    // null
    }
}