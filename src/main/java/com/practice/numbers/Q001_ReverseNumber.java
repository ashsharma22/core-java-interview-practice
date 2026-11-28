package com.practice.numbers;

/**
 * Q001. Reverse a number
 *
 * Scenario : Common warm-up question in interviews; tests digit extraction with % and /
 * Input    : 12345   Output: 54321
 * Approach : Take the last digit with % 10, append it to rev with rev*10 + digit, drop it with / 10
 * Key line : rev = rev * 10 + num % 10;
 * Remember : "Pick (%), Push (*10 +), Pop (/)"
 * Time     : O(d)   Space: O(1)   (d = number of digits)
 */
public class Q001_ReverseNumber {

    public static long reverseNumber(int num) {
        long rev = 0;                      // long, so a big reversed int doesn't overflow

        while (num != 0) {
            int digit = num % 10;          // last digit
            rev = rev * 10 + digit;        // ★ KEY LOGIC – shift rev left by one place, then add the digit
            num = num / 10;                // drop the last digit
        }
        return rev;
    }

    public static void main(String[] args) {
        System.out.println(reverseNumber(12345));      // 54321
        System.out.println(reverseNumber(1200));       // 21
        System.out.println(reverseNumber(7));          // 7
        System.out.println(reverseNumber(0));          // 0
        System.out.println(reverseNumber(-123));       // -321
        System.out.println(reverseNumber(1999999999)); // 9999999991 (would overflow as int)
    }
}