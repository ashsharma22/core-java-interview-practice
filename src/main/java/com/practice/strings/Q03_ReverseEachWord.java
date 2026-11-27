package com.practice.strings;

/**
 * Q3. Reverse Each Word, Keep Word Order (without StringBuilder.reverse())
 *
 * Scenario : Common string question in SDET rounds; tests split, nested loops and two pointers
 * Input    : "I love Java"   Output: "I evol avaJ"
 * Approach : A – split into words, reverse each with a backward loop, join with a space
 *            B – char array; find each word between spaces and swap it in place with two pointers
 * Key line : A – result.append(word.charAt(j));   B – swap chars[left] and chars[right]
 * Remember : A – "Split, flip each, glue with space"   B – "Find the wall, squeeze the word"
 * Time     : O(n)   Space: O(n)
 */
public class Q03_ReverseEachWord {

    // 🅰️ Approach A: Split + backward loop
    public static String reverseEachWord(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        String[] words = input.split(" ");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            for (int j = word.length() - 1; j >= 0; j--) {
                result.append(word.charAt(j));              // ★ KEY LOGIC – pick chars from the end of each word
            }
            if (i < words.length - 1) {
                result.append(" ");                         // space between words, not after the last
            }
        }
        return result.toString();
    }

    // 🅱️ Approach B: In place, two-pointer on a char array (no split)
    public static String reverseEachWordTwoPointer(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        char[] chars = input.toCharArray();
        int start = 0;

        for (int end = 0; end <= chars.length; end++) {     // <= so the last word is also caught
            if (end == chars.length || chars[end] == ' ') {
                int left = start, right = end - 1;
                while (left < right) {
                    char temp = chars[left];
                    chars[left] = chars[right];             // ★ KEY LOGIC – swap the outer chars, move inward
                    chars[right] = temp;
                    left++;
                    right--;
                }
                start = end + 1;                            // next word starts after the space
            }
        }
        return new String(chars);
    }

    public static void main(String[] args) {
        // Approach A
        System.out.println(reverseEachWord("I love Java"));            // I evol avaJ
        System.out.println(reverseEachWord("Selenium"));               // muineleS
        System.out.println(reverseEachWord(""));                       // (empty line)
        System.out.println(reverseEachWord(null));                     // null

        // Approach B
        System.out.println(reverseEachWordTwoPointer("I love Java"));  // I evol avaJ
        System.out.println(reverseEachWordTwoPointer("Selenium"));     // muineleS
        System.out.println(reverseEachWordTwoPointer(""));             // (empty line)
        System.out.println(reverseEachWordTwoPointer(null));           // null
    }
}