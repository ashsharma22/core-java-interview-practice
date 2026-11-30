package com.practice.arrays;

import java.util.Arrays;

/**
 * Q<No>. Largest and Second Largest Number (without sorting)
 *
 * Problem  : Find the largest and the second largest (distinct) number in an int array
 *            without sorting it. The array stays unchanged.
 * Scenario : Common array question in SDET / Java coding rounds to test single-pass logic.
 * Input    : {10, 5, 20, 8, 20, 15}   Output: Largest = 20, Second = 15
 *
 * Logic (how we solved it – best approach):
 *   1. Null / size check: need at least 2 elements.
 *   2. Start largest and second at Integer.MIN_VALUE (-2147483648), so any array value is bigger.
 *   3. Loop once over each number n:
 *        - n > largest            → old largest moves to second, largest = n
 *        - n > second && n != largest → second = n (skip duplicates of largest)
 *   4. If second is still MIN_VALUE, there is no second largest (all values same).
 * Key line : if (n > largest) { second = largest; largest = n; }
 *
 * Trick to remember : "New king? Old king becomes prince."
 *   New king                         → n > largest
 *   Old king becomes prince          → second = largest; largest = n;
 *   New prince (not a twin of king)  → n > second && n != largest
 *
 * (Optional) Time : O(n) – the loop runs once for each of the n elements.
 *            Space : O(1) – only two variables, no extra array or collection.
 */
public class Q01_LargestAndSecondLargest {

    // 🅰️ Best approach: single pass with two variables
    // Returns {largest, second}, or null if there is no valid second largest.
    public static int[] findLargestAndSecondLargest(int[] arr) {
        if (arr == null || arr.length < 2) {
            return null;                          // not enough elements
        }

        int largest = Integer.MIN_VALUE;          // -2147483648
        int second = Integer.MIN_VALUE;           // -2147483648

        for (int n : arr) {
            if (n > largest) {
                // ★ KEY LOGIC – old largest moves down to second, then update largest
                second = largest;
                largest = n;
            } else if (n > second && n != largest) {
                second = n;                       // n != largest skips duplicates of largest
            }
        }

        if (second == Integer.MIN_VALUE) {
            return null;                          // all values same, no second largest
        }
        return new int[]{largest, second};
    }

    // 🅱️ Optional approach: two passes – first find largest, then the biggest value not equal to it
    public static int[] findLargestAndSecondLargestTwoPass(int[] arr) {
        if (arr == null || arr.length < 2) {
            return null;
        }

        int largest = Integer.MIN_VALUE;
        for (int n : arr) {                       // pass 1: largest
            if (n > largest) {
                largest = n;
            }
        }

        int second = Integer.MIN_VALUE;
        for (int n : arr) {                       // pass 2: biggest value other than largest
            if (n != largest && n > second) {
                second = n;
            }
        }

        if (second == Integer.MIN_VALUE) {
            return null;
        }
        return new int[]{largest, second};
    }

    public static void main(String[] args) {
        int[] nums = {10, 5, 20, 8, 20, 15};
        int[] negatives = {-3, -1, -7, -2};
        int[] allSame = {7, 7, 7};
        int[] single = {4};

        // 🅰️ Single pass
        System.out.println(Arrays.toString(findLargestAndSecondLargest(nums)));      // [20, 15]
        System.out.println(Arrays.toString(findLargestAndSecondLargest(negatives))); // [-1, -2]
        System.out.println(Arrays.toString(findLargestAndSecondLargest(allSame)));   // null
        System.out.println(Arrays.toString(findLargestAndSecondLargest(single)));    // null
        System.out.println(Arrays.toString(findLargestAndSecondLargest(null)));      // null

        // 🅱️ Two pass
        System.out.println(Arrays.toString(findLargestAndSecondLargestTwoPass(nums)));      // [20, 15]
        System.out.println(Arrays.toString(findLargestAndSecondLargestTwoPass(negatives))); // [-1, -2]
        System.out.println(Arrays.toString(findLargestAndSecondLargestTwoPass(allSame)));   // null
    }
}
