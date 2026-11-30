package com.practice.numbers;

/**
 * Q19. Swap two numbers without a third variable
 *
 * Problem  : Swap the values of a and b. The values trade places; no extra
 *            variable is allowed.
 * Scenario : Common warm-up question to check basic arithmetic logic
 * Input    : a = 10, b = 20   Output: a = 20, b = 10
 *
 * Logic (how we solved it):
 *   1. Add both and store the total in a.
 *   2. Total minus b gives the old a; store it in b.
 *   3. Total minus the new b gives the old b; store it in a.
 * Key line : b = a - b;
 *
 * Trick to remember : "Add both, take b out, take a out."
 *   Add both   → a = a + b
 *   Take b out → b = a - b
 *   Take a out → a = a - b
 *
 * Time     : O(1)   Space: O(1)
 */
public class Q07_SwapNumbers {

    public static void swapUsingSum(int a, int b) {
        System.out.println("Before : a = " + a + ", b = " + b);
        a = a + b;          // ➕ a holds the total
        b = a - b;          // ★ KEY LOGIC – total minus old b = old a
        a = a - b;          // ➖ total minus new b (old a) = old b
        System.out.println("After  : a = " + a + ", b = " + b);
    }

    public static void main(String[] args) {
        swapUsingSum(10, 20);   // Before: a = 10, b = 20 | After: a = 20, b = 10
        swapUsingSum(-5, 8);    // Before: a = -5, b = 8  | After: a = 8, b = -5
    }
}