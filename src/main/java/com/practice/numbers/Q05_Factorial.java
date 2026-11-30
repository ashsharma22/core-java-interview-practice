package com.practice.numbers;

/**
 * Q<No>. Factorial (iterative)
 *
 * Scenario : Basic loop question asked in almost every Java/SDET screening round
 * Input    : 5   Output: 120
 * Approach : Start result at 1 and multiply it by every number from 2 to n
 * Key line : result *= i;
 * Remember : "Start at 1, multiply up to n"
 * Time     : O(n)   Space: O(1)
 */
public class Q05_Factorial {

    public static long factorialIterative(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers");
        }

        long result = 1;                 // 1, not 0 – multiplying by 0 gives 0

        for (int i = 2; i <= n; i++) {
            result *= i;                 // ★ KEY LOGIC – build the product 1 × 2 × ... × n
        }

        return result;                   // n = 0 or 1 → loop skipped → 1
    }

    public static void main(String[] args) {
        System.out.println(factorialIterative(5));   // 120
        System.out.println(factorialIterative(0));   // 1
        System.out.println(factorialIterative(1));   // 1
        System.out.println(factorialIterative(10));  // 3628800
        System.out.println(factorialIterative(20));  // 2432902008176640000 (max for long)
    }
}