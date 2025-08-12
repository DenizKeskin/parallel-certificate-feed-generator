package com.solvians.showcase;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration test to verify the end-to-end flow of certificate generation.
 * Ensures generated CSV rows have the correct structure, formats, and value ranges.
 */
class IntegrationTest {

    @Test
    void fullFlow_produces_expected_number_of_valid_csv_rows() {
        // Basic end-to-end check with fixed thread/quote counts
        int threads = 3;
        int quotes = 5;

        var generator = new CertificateUpdateGenerator(threads, quotes);

        long produced = generator.generateQuotes()
                .peek(u -> {
                    String csv = u.toCsv();
                    String[] parts = csv.split(",");

                    // Should have: timestamp, ISIN, bid, bidSize, ask, askSize
                    assertEquals(6, parts.length, "CSV should have 6 fields");

                    // ISIN format: 2 letters + 9 alphanumeric + 1 check digit
                    assertTrue(parts[1].matches("[A-Z]{2}[A-Z0-9]{9}\\d"),
                            "Invalid ISIN: " + parts[1]);

                    // Prices: 2 decimals, between 100.00 and 200.00 inclusive
                    double bid = parseDouble(parts[2]);
                    double ask = parseDouble(parts[4]);
                    assertTrue(bid >= 100.00 && bid <= 200.00, "Bid out of range: " + bid);
                    assertTrue(ask >= 100.00 && ask <= 200.00, "Ask out of range: " + ask);

                    // Sizes: integers within specified ranges
                    int bidSize = parseInt(parts[3]);
                    int askSize = parseInt(parts[5]);
                    assertTrue(bidSize >= 1000 && bidSize <= 5000, "BidSize out of range: " + bidSize);
                    assertTrue(askSize >= 1000 && askSize <= 10000, "AskSize out of range: " + askSize);
                })
                .count();

        // Verify total number of rows generated
        assertEquals(threads * quotes, produced, "Unexpected number of rows");
    }

    private static double parseDouble(String s) {
        return Double.parseDouble(s.trim());
    }

    private static int parseInt(String s) {
        return Integer.parseInt(s.trim());
    }
}
