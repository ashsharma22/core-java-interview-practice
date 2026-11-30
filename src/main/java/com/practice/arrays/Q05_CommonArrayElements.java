package com.practice.arrays;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Q<No>. Common elements of two arrays
 *
 * Problem  : Find the values present in both arrays. Each common value appears once,
 *            in arr2's order. The input arrays are not changed.
 * Scenario : Asked in SDET rounds to test HashSet usage; in real work, comparing
 *            expected vs actual IDs from UI and API.
 * Input    : {1, 2, 3, 4, 5, 2} and {2, 4, 6, 4, 5}   Output: [2, 4, 5]
 *
 * Logic (how we solved it – best approach):
 *   1. Null/empty check – return an empty set.
 *   2. Put every element of arr1 into a HashSet (O(1) lookup).
 *   3. Loop over arr2; if set1 contains the value, add it to a LinkedHashSet.
 *   4. The LinkedHashSet drops duplicates and keeps the order.
 * Key line : if (set1.contains(num)) common.add(num);
 *
 * Trick to remember : "Store one, scan the other, keep what matches."
 *   Store one            → set1.add(num)
 *   Scan the other       → for (int num : arr2)
 *   Keep what matches    → if (set1.contains(num)) common.add(num)
 *
 * (Optional) Time : O(n + m) – one pass over arr1 (n) and one over arr2 (m); each lookup is O(1).
 *            Space : O(n) – set1 holds up to n values from arr1.
 */
public class Q05_CommonArrayElements {

    public static Set<Integer> findCommonElements(int[] arr1, int[] arr2) {
        Set<Integer> common = new LinkedHashSet<>();   // empty – keeps order, no duplicates

        // 🛑 Null/empty check first
        if (arr1 == null || arr2 == null || arr1.length == 0 || arr2.length == 0) {
            return common;
        }

        // 📥 Store arr1 in a HashSet for O(1) lookup
        Set<Integer> set1 = new HashSet<>();
        for (int num : arr1) {
            set1.add(num);
        }

        // 🔍 Scan arr2 and keep the matches
        for (int num : arr2) {
            if (set1.contains(num)) {   // ★ KEY LOGIC – O(1) lookup replaces an inner loop
                common.add(num);        // a duplicate is ignored automatically
            }
        }
        return common;
    }

    public static void main(String[] args) {
        System.out.println(findCommonElements(new int[]{1, 2, 3, 4, 5, 2}, new int[]{2, 4, 6, 4, 5})); // [2, 4, 5]
        System.out.println(findCommonElements(new int[]{1, 3, 5}, new int[]{2, 4, 6}));                // []
        System.out.println(findCommonElements(new int[]{7, 7, 7}, new int[]{7}));                       // [7]
        System.out.println(findCommonElements(null, new int[]{1, 2}));                                  // []
    }
}