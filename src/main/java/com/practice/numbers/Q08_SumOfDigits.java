package com.practice.numbers;

/**
 * Q__. Sum of Digits
 *
 * Problem  : Given an integer, return the sum of its digits. The sign is ignored.
 * Scenario : Common warm-up number question in SDET / Java interviews.
 * Input    : 1234   Output: 10
 *
 * Logic (how we solved it – best approach):
 *   1. Take the absolute value so negative numbers work.
 *   2. While the number is greater than 0, add its last digit (n % 10) to sum.
 *   3. Drop the last digit (n / 10) and repeat until the number becomes 0.
 * Key line : sum += n % 10;
 *
 * Trick to remember : "Mod to grab, divide to drop."
 *   grab last digit → n % 10
 *   drop last digit → n / 10
 *
 * (Optional) Time : O(d) – the loop runs once for each of the d digits.
 *            Space : O(1) – only a few variables are used.
 */
public class Q08_SumOfDigits {

    public static int sumOfDigits(int num) {
        long n = Math.abs((long) num);   // long avoids overflow for Integer.MIN_VALUE
        int sum = 0;

        while (n > 0) {
            sum += n % 10;               // ★ KEY LOGIC – grab the last digit and add it
            n /= 10;                     // drop the last digit
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println(sumOfDigits(1234));    // 10
        System.out.println(sumOfDigits(0));       // 0
        System.out.println(sumOfDigits(-567));    // 18
        System.out.println(sumOfDigits(9));       // 9
    }
}