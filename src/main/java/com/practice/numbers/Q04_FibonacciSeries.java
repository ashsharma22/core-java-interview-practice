package com.practice.numbers;

/**
 * Q<No>. Fibonacci Series up to n (Iterative)
 *
 * Scenario : Classic warm-up question; checks loop logic and variable swapping
 * Input    : n = 7   Output: "0 1 1 2 3 5 8"
 * Approach : Keep a = 0, b = 1. Loop n times: print a, next = a + b, slide a = b, b = next.
 * Key line : int next = a + b; a = b; b = next;
 * Remember : "Print, Add, Slide"
 * Time     : O(n)   Space: O(1)
 */
public class Q04_FibonacciSeries {

    public static String fibonacciSeries(int n) {
        if (n <= 0) return "";

        StringBuilder sb = new StringBuilder();
        int a = 0, b = 1;

        for (int i = 0; i < n; i++) {
            sb.append(a).append(" ");   // 🖨️ print
            int next = a + b;           // ★ KEY LOGIC – next term = sum of previous two
            a = b;                      // ➡️ slide
            b = next;
        }
        return sb.toString().trim();
    }

    public static void main(String[] args) {
        System.out.println(fibonacciSeries(7));   // 0 1 1 2 3 5 8
        System.out.println(fibonacciSeries(1));   // 0
        System.out.println(fibonacciSeries(0));   // (empty)
    }
}