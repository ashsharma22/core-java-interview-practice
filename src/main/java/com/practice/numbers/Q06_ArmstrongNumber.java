package com.practice.numbers;

/**
 * Q18. Armstrong Number
 *
 * Scenario : Classic number-logic question; tests the %10 and /10 digit loop
 * Input    : 153   Output: true
 * Approach : Count digits, then add each digit raised to that count; compare with n
 * Key line : sum += (int) Math.pow(temp % 10, digits);
 * Remember : "Count, Power, Sum, Compare"
 * Time     : O(d)   Space: O(1)   (d = number of digits)
 */
public class Q06_ArmstrongNumber {

    public static boolean isArmstrong(int n) {
        if (n < 0) {
            return false;
        }

        int digits = String.valueOf(n).length();
        int temp = n;   // copy, because the loop reduces temp to 0
        int sum = 0;

        while (temp > 0) {
            int digit = temp % 10;
            sum += (int) Math.pow(digit, digits);   // ★ KEY LOGIC – digit raised to the digit count
            temp = temp / 10;
        }

        return sum == n;   // compare with the original n, not temp
    }

    public static void main(String[] args) {
        System.out.println(isArmstrong(153));   // true
        System.out.println(isArmstrong(370));   // true
        System.out.println(isArmstrong(9474));  // true
        System.out.println(isArmstrong(123));   // false
        System.out.println(isArmstrong(0));     // true
        System.out.println(isArmstrong(-153));  // false
    }
}