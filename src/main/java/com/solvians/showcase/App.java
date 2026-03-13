package com.solvians.showcase;

import java.util.stream.Stream;

/**
 * Hello world!
 */
public class App {
    public App(String threads, String quotes) {

    }

    public static void main(String[] args) {
        // Expecting 2 params ( (a) Number of threads, and (b) Number of certificate updates )
        if(args.length != 2) {
            throw new RuntimeException("Expect at least number of threads and number of quotes. But got: " + args);
        }


        int threads = Integer.parseInt(args[0]);
        int quotes = Integer.parseInt(args[1]);

        CertificateUpdateGenerator certificateUpdateGenerator = new CertificateUpdateGenerator(threads, quotes);
        Stream<CertificateUpdate> streams = certificateUpdateGenerator.generateQuotes();
        streams.forEach(certificateUpdate -> {
            System.out.println(certificateUpdate.toString());
        });
    }
}
