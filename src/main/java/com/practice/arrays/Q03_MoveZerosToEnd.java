package com.practice.arrays;

import java.util.Arrays;

/**
 * Q__. Move all zeros to the end
 *
 * Problem  : Move every 0 to the end of the array. The non-zero numbers keep their original order. Change the array in-place.
 * Scenario : Common array question in SDET/Java interviews (LeetCode 283).
 * Input    : [0,1,0,3,12]   Output: [1,3,12,0,0]
 *
 * Logic (how we solved it – best approach):
 *   1. Null or length < 2 → return, nothing to move.
 *   2. Write pointer j = 0 marks where the next non-zero should go.
 *   3. Loop i over the array; when arr[i] != 0, swap arr[i] with arr[j], then j++.
 *   4. Each swap pushes a zero to the right, so all zeros end up at the end.
 * Key line : swap arr[i] ↔ arr[j]; j++;
 *
 * Trick to remember : "Non-zero? Swap to j, then j++."
 *   Non-zero?   → if (arr[i] != 0)
 *   Swap to j   → temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
 *   then j++    → j++;
 *
 * (Optional) Time : O(n) – the loop runs once for each of the n elements.
 *            Space: O(1) – only i, j and temp; no extra array.
 */
public class Q03_MoveZerosToEnd {

    public static void moveZerosToEnd(int[] arr) {
        if (arr == null || arr.length < 2) return;   // 🛡️ nothing to move

        int j = 0;   // 📍 next slot for a non-zero; starts at index 0

        for (int i = 0; i < arr.length; i++) {       // classic for – index i is needed for the swap
            if (arr[i] != 0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;   // ★ KEY LOGIC – swap first, then j++; else the value lands one slot late
            }
        }
    }

    public static void main(String[] args) {
        int[] a = {0, 1, 0, 3, 12};
        moveZerosToEnd(a);
        System.out.println(Arrays.toString(a));   // [1, 3, 12, 0, 0]

        int[] b = {0, 0, 1};
        moveZerosToEnd(b);
        System.out.println(Arrays.toString(b));   // [1, 0, 0]

        int[] c = {1, 2, 3};
        moveZerosToEnd(c);
        System.out.println(Arrays.toString(c));   // [1, 2, 3]

        int[] d = {0};
        moveZerosToEnd(d);
        System.out.println(Arrays.toString(d));   // [0]
    }
}