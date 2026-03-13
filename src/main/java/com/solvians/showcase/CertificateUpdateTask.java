package com.solvians.showcase;

import java.util.concurrent.Callable;

public class CertificateUpdateTask implements Callable<String> {
    private final CertificateUpdate update;

    public CertificateUpdateTask(CertificateUpdate update) {
        this.update = update;
    }

    @Override
    public String call() throws Exception {
        return update.generateCertificate();
    }
}
