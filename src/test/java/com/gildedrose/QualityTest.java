package com.gildedrose;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class QualityTest {

    @Test
    void increaseAddsOne() {
        assertEquals(new Quality(11), new Quality(10).increase());
    }

    @Test
    void increaseDoesNotExceedMaximum() {
        assertEquals(new Quality(50), new Quality(50).increase());
    }

    @Test
    void decreaseSubtractsOne() {
        assertEquals(new Quality(9), new Quality(10).decrease());
    }

    @Test
    void decreaseDoesNotGoBelowZero() {
        assertEquals(new Quality(0), new Quality(0).decrease());
    }

    @Test
    void dropResetsToZero() {
        assertEquals(new Quality(0), new Quality(37).drop());
    }
}