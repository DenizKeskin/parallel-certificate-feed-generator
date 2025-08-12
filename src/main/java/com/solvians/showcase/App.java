package com.solvians.showcase;

import java.util.Arrays;

/**
 * Entry point of the certificate feed generator application.
 *
 * Expected arguments:
 * - Number of threads (int)
 * - Number of certificate updates per thread (int)
 *
 * The program generates and prints certificate updates in CSV format.
 */
public class App {

    private final int threads;
    private final int quotes;

    /**
     * Parse and store arguments for later execution.
     * NumberFormatException will be thrown here if inputs are not valid integers.
     */
    public App(String threads, String quotes) {
        this.threads = Integer.parseInt(threads);
        this.quotes  = Integer.parseInt(quotes);
    }

    /** Triggers generation and prints CSV lines to stdout. */
    public void run() {
        CertificateUpdateGenerator generator = new CertificateUpdateGenerator(threads, quotes);
        generator.generateQuotes().forEach(u -> System.out.println(u.toCsv()));
    }

    public static void main(String[] args) {
        // Ensure we have the required arguments
        if (args.length < 2) {
            throw new RuntimeException(
                    "Expect at least number of threads and number of quotes. But got: " + Arrays.toString(args)
            );
        }
        new App(args[0], args[1]).run();
    }
}
