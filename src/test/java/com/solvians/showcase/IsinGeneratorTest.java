package com.solvians.showcase;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IsinGeneratorTest {

    @Test
    void checkDigit_knownExample() {
        assertEquals(6, IsinGenerator.computeCheckDigit("DE123456789"));
    }

    @Test
    void checkDigit_rejectsWrongLength() {
        assertThrows(IllegalArgumentException.class,
                () -> IsinGenerator.computeCheckDigit("DE123")); // short
        assertThrows(IllegalArgumentException.class,
                () -> IsinGenerator.computeCheckDigit("DE1234567890")); // long
        assertThrows(IllegalArgumentException.class,
                () -> IsinGenerator.computeCheckDigit(null));
    }

    @Test
    void generate_formatAndCheckDigitMatch() {
        IsinGenerator gen = new IsinGenerator();
        String isin = gen.generate();

        assertNotNull(isin);
        assertEquals(12, isin.length());
        assertTrue(isin.matches("[A-Z]{2}[A-Z0-9]{9}\\d"));

        String core = isin.substring(0, 11);
        int expected = IsinGenerator.computeCheckDigit(core);
        int actual = isin.charAt(11) - '0';
        assertEquals(expected, actual);
    }
    @Test
    void rejectsIllegalCharInCore() {
        // if the 11-char core contains anything other than letters or digits, we expect an error
        assertThrows(IllegalArgumentException.class,
                () -> IsinGenerator.computeCheckDigit("DE12345#789"));
    }
}
