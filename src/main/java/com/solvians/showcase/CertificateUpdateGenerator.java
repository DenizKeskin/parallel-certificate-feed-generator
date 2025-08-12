package com.solvians.showcase;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Stream;

/**
 * Generates simulated certificate updates containing timestamp, ISIN,
 * bid/ask prices and sizes. Supports multi-thread style data production
 * by returning results as a parallel stream.
 */
public class CertificateUpdateGenerator {
    private final int threads;
    private final int quotes;

    /**
     * @param threads number of simulated threads
     * @param quotes  number of certificate updates per thread
     */
    public CertificateUpdateGenerator(int threads, int quotes) {
        this.threads = threads;
        this.quotes = quotes;
    }

    /**
     * Generates (threads * quotes) certificate updates and returns them
     * as a parallel stream for efficient processing.
     */
    public Stream<CertificateUpdate> generateQuotes() {
        final int total = threads * quotes;
        final List<CertificateUpdate> updates = new ArrayList<>(total);
        final IsinGenerator isinGen = new IsinGenerator();
        final ThreadLocalRandom rnd = ThreadLocalRandom.current();

        for (int i = 0; i < total; i++) {
            long ts = System.currentTimeMillis();
            String isin = isinGen.generate();

            BigDecimal bid = price(rnd);
            BigDecimal ask = price(rnd);

            // Sizes within specified inclusive ranges
            int bidSize = rnd.nextInt(1000, 5000 + 1);
            int askSize = rnd.nextInt(1000, 10000 + 1);

            updates.add(new CertificateUpdate(ts, isin, bid, bidSize, ask, askSize));
        }

        // Return as parallel stream to simulate concurrent processing
        return updates.parallelStream();
    }

    /**
     * Generates a random price between 100.00 and 200.00 (inclusive after scaling).
     */
    private static BigDecimal price(ThreadLocalRandom rnd) {
        double v = 100.00 + rnd.nextDouble(0.0, 100.0);
        return BigDecimal.valueOf(v).setScale(2, RoundingMode.HALF_UP);
    }
}
