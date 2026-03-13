package com.solvians.showcase;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CertificateUpdateGenerator {
    private final int threads;
    private final int quotes;

    public CertificateUpdateGenerator(int threads, int quotes) {
        this.threads = threads;
        this.quotes = quotes;
    }

    public Stream<CertificateUpdate> generateQuotes() {
//        ThreadLocalRandom random = ThreadLocalRandom.current();

        // TODO: Implement me.
        ForkJoinPool jobPool = new ForkJoinPool(threads);


//        List<CertificateUpdate> updateList = new ArrayList<CertificateUpdate>();
//        for (int i = 0; i < threads * quotes; i++) {
//            updateList.add(new CertificateUpdate());
//        }

        try {
            List<CertificateUpdate> certificateUpdatesResult = jobPool.submit(() ->
                    Stream.generate(CertificateUpdate::new)
                            .parallel()
                            .limit(quotes)
                            .peek(CertificateUpdate::generateCertificate)
                            .collect(Collectors.toList())
            ).get();

            return certificateUpdatesResult.stream();

        } catch (Exception e) {
            throw new RuntimeException("Execution failed", e);
        } finally {
            jobPool.shutdown();
        }

//        return Stream.generate(CertificateUpdate::new).parallel().limit(quotes).map();
    }
}
