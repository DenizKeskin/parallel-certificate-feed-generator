package com.solvians.showcase;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Stream;

public class CertificateUpdateGenerator {
    private final int threads;
    private final int quotes;

    public CertificateUpdateGenerator(int threads, int quotes) {
        this.threads = threads;
        this.quotes = quotes;
    }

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

            int bidSize = rnd.nextInt(1000, 5000 + 1);   // inclusive [1000, 5000]
            int askSize = rnd.nextInt(1000, 10000 + 1);  // inclusive [1000, 10000]

            updates.add(new CertificateUpdate(ts, isin, bid, bidSize, ask, askSize));
        }

        // Keep both: we used a list, and we expose it as a parallel stream
        return updates.parallelStream();
    }

    private static BigDecimal price(ThreadLocalRandom rnd) {
        double v = 100.00 + rnd.nextDouble(0.0, 100.0); // 100.00–200.00 (200.00 is possible after scaling)
        return BigDecimal.valueOf(v).setScale(2, RoundingMode.HALF_UP);
    }
}
