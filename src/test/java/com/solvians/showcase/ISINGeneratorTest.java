package com.solvians.showcase;

import org.junit.jupiter.api.Test;

import java.util.concurrent.ThreadLocalRandom;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class ISINGeneratorTest {

    @Test
    public void generateISIN() {
        ISINGenerator generator = new ISINGenerator(ThreadLocalRandom.current());

        String isin = generator.generateISIN();

        assertEquals(12, isin.length());
    }

    @Test
    public void generateRandomISIN() {
        ISINGenerator generator = new ISINGenerator(ThreadLocalRandom.current());

        String isin1 = generator.generateISIN();
        String isin2 = generator.generateISIN();

        assertNotEquals(isin1, isin2, "Generated ISINs should be random and not duplicate.");

    }
}
