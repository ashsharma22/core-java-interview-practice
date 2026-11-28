package com.practice.strings;

/**
 * Q012. Sum of digits in a string
 *
 * Scenario : Common string warm-up; also used to pull numeric data out of mixed text in test data.
 * Input    : "ab1c2 3zd9"   Output: 15
 * Approach : A) Enhanced for loop – check isDigit, add ch - '0' to sum.
 *            B) Streams – chars() → filter(isDigit) → map(c - '0') → sum().
 * Key line : sum = sum + ch - '0';
 * Remember : "Check digit, minus zero, add to hero"  |  Streams: "C-K-M-S"
 * Time     : O(n)   Space: A) O(n) for toCharArray copy, B) O(1)
 */
public class Q012_SumOfDigitsInString {

    // 🅰️ Enhanced for loop
    public static int sumOfDigits(String input) {
        if (input == null || input.isEmpty()) {
            System.out.println("String is null or empty, printing 0");
            return 0;
        }
        int sum = 0;
        for (char ch : input.toCharArray()) {
            if (Character.isDigit(ch)) {
                sum = sum + ch - '0';   // ★ KEY LOGIC – '3' - '0' = 51 - 48 = 3 (char code → digit value)
            }
        }
        return sum;
    }

    // 🅱️ Java 8 Streams
    public static int sumOfDigitsStreams(String input) {
        if (input == null || input.isEmpty()) {
            System.out.println("String is null or empty, printing 0");
            return 0;
        }
        return input.chars()                    // char codes: 97, 98, 49, ...
                .filter(Character::isDigit) // keep digits only
                .map(c -> c - '0')          // ★ KEY LOGIC – code → digit value
                .sum();                     // add all, return int
    }

    public static void main(String[] args) {
        System.out.println("Sum of digits: " + sumOfDigits("ab1c2 3zd9"));        // 15
        System.out.println("Sum of digits: " + sumOfDigits("abc"));               // 0
        System.out.println("Sum of digits: " + sumOfDigits(null));                // 0

        System.out.println("Sum of digits: " + sumOfDigitsStreams("ab1c2 3zd9")); // 15
        System.out.println("Sum of digits: " + sumOfDigitsStreams("9x9y9"));      // 27
        System.out.println("Sum of digits: " + sumOfDigitsStreams(""));           // 0
    }
}