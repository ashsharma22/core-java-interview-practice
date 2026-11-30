package com.practice.arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Q<No>. Two Sum
 *
 * Problem  : Given an int array and a target, return the indices of the two numbers
 *            that add up to the target. The same element can't be used twice.
 * Scenario : Asked in almost every SDET/developer coding round to test HashMap use.
 * Input    : nums = [3, 2, 4], target = 6   Output: [1, 2]
 *
 * Logic (how we solved it – best approach):
 *   1. Create an empty HashMap: value → index.
 *   2. For each number, complement = target - nums[i].
 *   3. If the complement is already in the map → return {map index, i}.
 *   4. Otherwise put nums[i] → i in the map and move on.
 * Key line : if (seen.containsKey(complement)) return new int[]{seen.get(complement), i};
 *
 * Trick to remember : "Need it? Seen it? Return. Else store."
 *   Need it   → int complement = target - nums[i];
 *   Seen it?  → seen.containsKey(complement)
 *   Return    → new int[]{seen.get(complement), i}
 *   Else store→ seen.put(nums[i], i);
 *
 * Time : O(n) – the loop runs once for each of the n elements; each map lookup is O(1).
 * Space: O(n) – in the worst case the map stores all n elements.
 */
public class Q04_ComplementSum {

    public static int[] twoSum(int[] nums, int target) {
        // 🛑 Null/empty check – a pair needs at least 2 elements
        if (nums == null || nums.length < 2) {
            return new int[]{};
        }

        Map<Integer, Integer> seen = new HashMap<>();   // {} – value → index, nothing seen yet

        for (int i = 0; i < nums.length; i++) {          // normal for – we need the index i
            int complement = target - nums[i];          // 🎯 the number we still need

            // ★ KEY LOGIC – check BEFORE put, so an element never pairs with itself
            if (seen.containsKey(complement)) {
                return new int[]{seen.get(complement), i};
            }

            seen.put(nums[i], i);                        // 📥 store for later numbers
        }

        return new int[]{};                              // ❌ no pair found
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9)));  // [0, 1]
        System.out.println(Arrays.toString(twoSum(new int[]{3, 2, 4}, 6)));       // [1, 2]
        System.out.println(Arrays.toString(twoSum(new int[]{3, 3}, 6)));          // [0, 1]
        System.out.println(Arrays.toString(twoSum(new int[]{1, 2}, 10)));         // []
        System.out.println(Arrays.toString(twoSum(null, 5)));                     // []
    }
}