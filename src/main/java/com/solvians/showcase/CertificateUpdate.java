package com.solvians.showcase;

import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;

public class CertificateUpdate {

//    Timestamp (number of milliseconds since January 1, 1970, 00:00:00 GMT)
//    ISIN (string, 2 random uppercase alphabets + 9 random alphanumeric characters + 1 check digit)
//    Bid Price (random number, 2 decimal places, range between 100.00 and 200.00 inclusive)
//    Bid Size (random number, 0 decimal place, range between 1,000 and 5,000 inclusive)
//    Ask Price (random number, 2 decimal places, range between 100.00 and 200.00 inclusive)
//    Ask Size (random number, 0 decimal place, range between 1,000 and 10,000 inclusive)
//    ISIN check digit calculation:

    private Long timestamp;
    private String isin;
    private Double bidPrice;
    private Integer bidSize;
    private Double askPrice;
    private Integer askSize;

    private ThreadLocalRandom localRandom = ThreadLocalRandom.current();

    public CertificateUpdate() {
    }

//    public CertificateUpdate(Long timestamp, String isin, Double bidPrice, Integer bidSize, Double askPrice) {
//        this.timestamp = timestamp;
//        this.isin = isin;
//        this.bidPrice = bidPrice;
//        this.bidSize = bidSize;
//        this.askPrice = askPrice;
//    }

    public String generateCertificate() {
        timestamp = System.currentTimeMillis();
        isin = generateIsin();
        bidPrice = generateBidPrice();
        bidSize = generateBidSize();
        askPrice = generateAskPrice();
        askSize = generateAskSize();

        return this.toString();
    }

    private String generateIsin() {
        ISINGenerator isinGenerator = new ISINGenerator(localRandom);
        return isinGenerator.generateISIN();
    }

    private Double generateBidPrice() {
        Double bidPrice = localRandom.nextDouble(100.00, 200.01);
        if(bidPrice > 200) {
            return 200.00;
        }

        return bidPrice;
    }

    private Integer generateBidSize() {
        Integer bidSize = localRandom.nextInt(1000, 5001);
        return bidSize;
    }

    private Double generateAskPrice() {
        Double askPrice = localRandom.nextDouble(100.00, 200.01);
        if(askPrice > 200) {
            return 200.00;
        }

        return askPrice;
    }

    private Integer generateAskSize() {
        Integer askSize = localRandom.nextInt(1000, 10001);
        return askSize;
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "%d,%s,%.2f,%d,%.2f,%d",
        timestamp, isin, bidPrice, bidSize, askPrice, askSize);
    }



    // TODO: implement me.
}
