package com.practice.arrays;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/**
 * Q<No>. Find duplicates in an int array in O(n)
 *
 * Problem  : Return every value that appears more than once, each listed only once.
 *            The array is only read, never changed.
 * Scenario : Common SDET round question; same idea as finding duplicate test IDs / emails in data.
 * Input    : {4, 2, 7, 2, 4, 4, 9}   Output: [2, 4]
 *
 * Logic (how we solved it – best approach):
 *   1. Null/empty check → return empty set.
 *   2. Create two sets: seen (visited numbers) and duplicates (LinkedHashSet – keeps order, stores once).
 *   3. Enhanced for loop over the array; try seen.add(num).
 *   4. If add() returns false, num was already seen → add it to duplicates.
 * Key line : if (!seen.add(num)) duplicates.add(num);
 *
 * Trick to remember : "Can't add? It's a dup!"
 *   Can't add  → !seen.add(num)
 *   It's a dup → duplicates.add(num)
 *
 * Time : O(n) – the loop runs once for each of the n elements; HashSet add() is O(1) on average.
 * Space: O(n) – in the worst case seen stores all n values.
 */
public class Q02_FindDuplicatesInArray {

    // 🅰️ Best approach – HashSet: add() returns false for a duplicate
    public static Set<Integer> findDuplicates(int[] arr) {
        Set<Integer> duplicates = new LinkedHashSet<>();   // {} – no repeats found yet
        if (arr == null || arr.length == 0) {
            return duplicates;                             // 🛑 nothing to scan
        }

        Set<Integer> seen = new HashSet<>();               // {} – nothing visited yet

        for (int num : arr) {                              // 🔁 enhanced for – only values needed
            if (!seen.add(num)) {                          // ★ KEY LOGIC – add() returns false if num already in seen
                duplicates.add(num);                       // set ignores a third occurrence
            }
        }
        return duplicates;                                 // 🏁 [2, 4]
    }

    // 🅱️ Optional approach – LinkedHashMap frequency count (also gives how many times each repeats)
    public static Map<Integer, Integer> findDuplicatesWithCount(int[] arr) {
        Map<Integer, Integer> count = new LinkedHashMap<>();        // {} – one map, keeps first-appearance order
        if (arr == null || arr.length == 0) {
            return count;                                           // 🛑 nothing to scan
        }

        for (int num : arr) {                                       // 🔁 count each number
            count.put(num, count.getOrDefault(num, 0) + 1);         // ★ KEY LOGIC – 0 if new, else old count + 1
            // short form: count.merge(num, 1, Integer::sum);
        }
        // after loop → {4=3, 2=2, 7=1, 9=1}

        count.values().removeIf(c -> c == 1);                       // 🧹 drop non-duplicates
        return count;                                               // 🏁 {4=3, 2=2}
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, 7, 2, 4, 4, 9};

        System.out.println(findDuplicates(arr));                    // [2, 4]
        System.out.println(findDuplicatesWithCount(arr));           // {4=3, 2=2}

        System.out.println(findDuplicates(new int[]{1, 2, 3}));     // []
        System.out.println(findDuplicates(new int[]{}));            // []
        System.out.println(findDuplicates(null));                   // []
    }
}