package com.solvians.showcase;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class ISINGenerator {

    private ThreadLocalRandom localRandom;
    private static final String ALPHA = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String ALPHANUMERIC = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final Integer ISIN_RAW_LENGTH = 11;
    private static final Integer ISIN_LENGTH = 12;


    public ISINGenerator(ThreadLocalRandom localRandom) {
        this.localRandom = localRandom;
    }

    public String generateISIN() {
        // Assuming its running in a single thread
        StringBuilder isinRawSb = new StringBuilder(ISIN_RAW_LENGTH);

        for(int i = 0; i < 2; i++) {
            isinRawSb.append(ALPHA.charAt(localRandom.nextInt(ALPHA.length())));
        }

        for(int i = 0; i < 9; i++) {
            isinRawSb.append(ALPHANUMERIC.charAt(localRandom.nextInt(ALPHA.length())));
        }

        String isinRaw = isinRawSb.toString();

        Integer isinCheckDigit = generateIsinCheckDigit(isinRaw);

        StringBuilder isinSb = new StringBuilder(ISIN_LENGTH);
        isinSb.append(isinRaw);
        isinSb.append(isinCheckDigit);

        return isinSb.toString();
    }

    private Integer generateIsinCheckDigit(String isinRaw) {
        ArrayList<Integer> isinRawDigits = new ArrayList<>(ISIN_RAW_LENGTH);

        for(int i = 0; i < isinRaw.length(); i++) {
            char c = isinRaw.charAt(i);
            if(Character.isLetter(c)) {
                isinRawDigits.add((Character.toUpperCase(c) - 55));        //
            } else if (Character.isDigit(c)) {
                isinRawDigits.add(Character.getNumericValue(c));
            } else {
                throw new RuntimeException("Unexpected character found in ISIN generation");
            }
        }

        List<Integer> isinTransformedSingleDigits = Utils.processToSingleDigits(isinRawDigits);

        ArrayList<Integer> isinMultipliedDigits = new ArrayList<>();
        boolean doMultiply = true;
        for (int i = isinTransformedSingleDigits.size() - 1; i >= 0; i--) {
            Integer val = isinTransformedSingleDigits.get(i);
            if(doMultiply) {
                isinMultipliedDigits.add(val * 2);
            } else {
                isinMultipliedDigits.add(val);
            }

            doMultiply = !doMultiply;
        }

        Collections.reverse(isinMultipliedDigits);

        List<Integer> isinMultipliedDigitsToSingleDigits = Utils.processToSingleDigits(isinMultipliedDigits);

        Integer isinDigitsSum = isinMultipliedDigitsToSingleDigits.stream().mapToInt(Integer::intValue).sum();

        Integer smallestMultiple = (isinDigitsSum / 10 + 1) * 10;

        return smallestMultiple - isinDigitsSum;
    }
}
