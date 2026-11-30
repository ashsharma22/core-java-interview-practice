package com.practice.numbers;

/**
 * Q__. Check Prime Number + Print Primes 1 to 100
 *
 * Scenario : Classic number-logic warm-up asked in SDET coding rounds
 * Input    : 7   Output: true   |   Range 1–100 → 2 3 5 7 ... 97
 * Approach : n <= 1 is not prime; try divisors from 2 while i*i <= n; any divisor → not prime
 * Key line : if (n % i == 0) return false;
 * Remember : "Divisors come in pairs – check only till the square root"
 * Time     : O(√n) per check   Space: O(1)
 */
public class Q03_PrimeNumber {

    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;                    // 0, 1 and negatives are not prime
        }
        for (int i = 2; i * i <= n; i++) {   // stop at √n
            if (n % i == 0) {
                return false;                // ★ KEY LOGIC – found a divisor, so not prime
            }
        }
        return true;                         // no divisor found
    }

    public static void printPrimes(int start, int end) {
        for (int num = start; num <= end; num++) {
            if (isPrime(num)) {
                System.out.print(num + " ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println(isPrime(7));    // true
        System.out.println(isPrime(10));   // false
        System.out.println(isPrime(1));    // false
        System.out.println(isPrime(2));    // true

        printPrimes(1, 100);
        // 2 3 5 7 11 13 17 19 23 29 31 37 41 43 47 53 59 61 67 71 73 79 83 89 97
    }
}