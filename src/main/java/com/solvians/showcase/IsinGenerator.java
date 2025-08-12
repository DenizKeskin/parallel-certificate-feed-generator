package com.solvians.showcase;

import java.util.concurrent.ThreadLocalRandom;

public class IsinGenerator {

    // Character sets for letters and alphanumeric values
    private static final char[] LETTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
    private static final char[] ALNUM   = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".toCharArray();

    /**
     * Generates a random valid ISIN.
     * Format: 2 letters + 9 alphanumeric characters + 1 check digit
     */
    public String generate() {
        ThreadLocalRandom rnd = ThreadLocalRandom.current();

        // First 2 letters
        StringBuilder core = new StringBuilder(11);
        core.append(LETTERS[rnd.nextInt(LETTERS.length)]);
        core.append(LETTERS[rnd.nextInt(LETTERS.length)]);

        // Next 9 alphanumeric characters
        for (int i = 0; i < 9; i++) {
            core.append(ALNUM[rnd.nextInt(ALNUM.length)]);
        }

        // Calculate check digit
        int check = computeCheckDigit(core.toString());
        core.append(check);

        return core.toString();
    }

    /**
     * Computes the check digit for an 11-character ISIN core (without the check digit).
     */
    public static int computeCheckDigit(String core) {
        if (core == null || core.length() != 11) {
            throw new IllegalArgumentException("ISIN core must be exactly 11 characters. Given: " + core);
        }

        // Convert letters to their numeric equivalents and append digits one by one
        StringBuilder digits = new StringBuilder();
        for (char ch : core.toCharArray()) {
            if (Character.isDigit(ch)) {
                digits.append(ch);
            } else if (Character.isLetter(ch)) {
                int val = 10 + (Character.toUpperCase(ch) - 'A'); // A=10 ... Z=35
                digits.append(val / 10).append(val % 10);
            } else {
                throw new IllegalArgumentException("Invalid character in ISIN core: " + ch);
            }
        }

        // Starting from the rightmost digit, double every other digit
        int sum = 0;
        boolean doubleIt = true; // Rightmost digit is doubled first
        for (int i = digits.length() - 1; i >= 0; i--) {
            int d = digits.charAt(i) - '0';
            if (doubleIt) {
                int v = d * 2;
                sum += (v > 9) ? (v - 9) : v; // Sum of the digits
            } else {
                sum += d;
            }
            doubleIt = !doubleIt;
        }

        int mod = sum % 10;
        return (mod == 0) ? 0 : (10 - mod);
    }
}
