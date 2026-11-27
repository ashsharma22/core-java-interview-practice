package com.practice.strings;

/**
 * Scenario: Reverse a String without using the built-in reverse() method.
 * Example : "Selenium" -> "muineleS"
 * Edge cases: null returns null, empty string returns empty string.
 */
public class Q01_ReverseString {

    // Approach 1: loop from the last character to the first and join each one to a new String.
    // Time O(n^2): String is immutable, so every '+' creates a new String object.
    public static String reverseUsingLoop(String input) {
        if (input == null) {
            return null;
        }
        String reversed = "";
        for (int i = input.length() - 1; i >= 0; i--) {
            reversed = reversed + input.charAt(i);
        }
        return reversed;
    }

    // Approach 2: convert to a char array and swap characters from both ends towards the middle.
    // Time O(n): only n/2 swaps, and no new String is created inside the loop.
    public static String reverseUsingCharArray(String input) {
        if (input == null) {
            return null;
        }
        char[] chars = input.toCharArray();
        int left = 0;
        int right = chars.length - 1;
        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }
        return new String(chars);
    }


    // Approach 3: loop from the last character to the first and append each one to a StringBuilder.
    // Time O(n): StringBuilder is mutable, so append() updates the same object.
    public static String reverseUsingStringBuilder(String input) {
        if (input == null) {
            return null;
        }

        String reversed = "";
        StringBuilder sb=new StringBuilder();

        for (int i = input.length() - 1; i >= 0; i--) {
            sb.append(input.charAt(i));
        }
        reversed=sb.toString();
        return reversed;
    }

    // Runs each approach on "Selenium", plus the empty and null edge cases.
    public static void main(String[] args) {
        String input = "Selenium";
        System.out.println("Loop          : " + reverseUsingLoop(input));
        System.out.println("Char array    : " + reverseUsingCharArray(input));
        System.out.println("Empty         : '" + reverseUsingCharArray("") + "'");
        System.out.println("Null          : " + reverseUsingCharArray(null));
        System.out.println("StringBuilder : " + reverseUsingStringBuilder(input));
    }
}