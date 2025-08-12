package com.solvians.showcase;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Utility class for generating valid ISIN (International Securities Identification Number)
 * strings according to the ISO 6166 standard format.
 */
public class IsinGenerator {

    // Character sets for ISIN generation
    private static final char[] LETTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
    private static final char[] ALNUM   = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".toCharArray();

    /**
     * Generates a random valid ISIN.
     * Format: 2 uppercase letters (country code) +
     *         9 alphanumeric characters +
     *         1 numeric check digit.
     *
     * @return a valid ISIN string
     */
    public String generate() {
        ThreadLocalRandom rnd = ThreadLocalRandom.current();

        // First 2 uppercase letters
        StringBuilder core = new StringBuilder(11);
        core.append(LETTERS[rnd.nextInt(LETTERS.length)]);
        core.append(LETTERS[rnd.nextInt(LETTERS.length)]);

        // Next 9 alphanumeric characters
        for (int i = 0; i < 9; i++) {
            core.append(ALNUM[rnd.nextInt(ALNUM.length)]);
        }

        // Append computed check digit
        int check = computeCheckDigit(core.toString());
        core.append(check);

        return core.toString();
    }

    /**
     * Computes the ISIN check digit using the Luhn algorithm.
     *
     * @param core the first 11 characters of an ISIN (letters/numbers only)
     * @return the check digit (0–9)
     * @throws IllegalArgumentException if the input is null, not length 11,
     *                                  or contains invalid characters
     */
    public static int computeCheckDigit(String core) {
        if (core == null || core.length() != 11) {
            throw new IllegalArgumentException("ISIN core must be exactly 11 characters. Given: " + core);
        }

        // Convert letters to numbers (A=10 ... Z=35) and append digits
        StringBuilder digits = new StringBuilder();
        for (char ch : core.toCharArray()) {
            if (Character.isDigit(ch)) {
                digits.append(ch);
            } else if (Character.isLetter(ch)) {
                int val = 10 + (Character.toUpperCase(ch) - 'A');
                digits.append(val / 10).append(val % 10);
            } else {
                throw new IllegalArgumentException("Invalid character in ISIN core: " + ch);
            }
        }

        // Luhn algorithm: starting from the right, double every other digit
        int sum = 0;
        boolean doubleIt = true;
        for (int i = digits.length() - 1; i >= 0; i--) {
            int d = digits.charAt(i) - '0';
            if (doubleIt) {
                int v = d * 2;
                sum += (v > 9) ? (v - 9) : v; // sum of digits
            } else {
                sum += d;
            }
            doubleIt = !doubleIt;
        }

        int mod = sum % 10;
        return (mod == 0) ? 0 : (10 - mod);
    }
}
