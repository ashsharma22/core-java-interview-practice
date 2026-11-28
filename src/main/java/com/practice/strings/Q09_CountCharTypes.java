package com.practice.strings;

/**
 * Q09. Count vowels, consonants, digits and special characters
 *
 * Scenario : Common string question; also used in input validation (password rules)
 * Input    : "Hello World 123 @#!"
 * Output   : Vowels: 3 | Consonants: 7 | Digits: 3 | Special: 3
 * Approach : Loop each char once; check letter (vowel/consonant) → digit → space (skip) → else special.
 * Key line : if ("aeiou".indexOf(ch) != -1) vowels++;
 * Remember : "Letter first, then vowel; digit next; space skip; rest is special"
 * Time     : O(n)   Space: O(1)
 */
public class Q09_CountCharTypes {

    public static void countCharTypes(String str) {
        if (str == null || str.isEmpty()) {                       // 🛑 null/empty check
            System.out.println("Input is null or empty");
            return;
        }

        str = str.toLowerCase();                                  // 🔡 check only a e i o u
        int vowels = 0, consonants = 0, digits = 0, special = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (Character.isLetter(ch)) {                         // 🔤 letter first
                if ("aeiou".indexOf(ch) != -1) {                  // ★ KEY LOGIC – vowel only inside letter check
                    vowels++;
                } else {
                    consonants++;
                }
            } else if (Character.isDigit(ch)) {                   // 🔢 digit
                digits++;
            } else if (Character.isWhitespace(ch)) {              // ⏭️ skip spaces
                continue;
            } else {                                              // ✳️ everything else
                special++;
            }
        }

        System.out.println("Vowels: " + vowels + " | Consonants: " + consonants
                + " | Digits: " + digits + " | Special: " + special);
    }

    public static void main(String[] args) {
        countCharTypes("Hello World 123 @#!");   // Vowels: 3 | Consonants: 7 | Digits: 3 | Special: 3
        countCharTypes("Java8@2026");            // Vowels: 2 | Consonants: 2 | Digits: 5 | Special: 1
        countCharTypes("AEIOU");                 // Vowels: 5 | Consonants: 0 | Digits: 0 | Special: 0
        countCharTypes("");                      // Input is null or empty
        countCharTypes(null);                    // Input is null or empty
    }
}