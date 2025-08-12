package com.solvians.showcase;

import java.util.Arrays;

public class App {
    // Currently unused, kept here for potential future use or compatibility
    public App(String threads, String quotes) { }

    public static void main(String[] args) {
        // Check that at least two arguments are provided
        if (args.length < 2) {
            throw new RuntimeException(
                    "Expect at least number of threads and number of quotes. But got: " + Arrays.toString(args)
            );
        }

        // Parsing arguments, will throw NumberFormatException if invalid
        int threads = Integer.parseInt(args[0]);
        int quotes  = Integer.parseInt(args[1]);

        // Generate updates and print them in CSV format
        CertificateUpdateGenerator generator = new CertificateUpdateGenerator(threads, quotes);
        generator.generateQuotes()
                .forEach(update -> System.out.println(update.toCsv()));
    }
}
