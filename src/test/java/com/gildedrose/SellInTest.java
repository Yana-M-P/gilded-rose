package com.gildedrose;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SellInTest {

    @Test
    void passDayDecreasesByOne() {
        assertEquals(new SellIn(4), new SellIn(5).passDay());
    }

    @Test
    void hasPassedIsFalseOnLastDay() {
        assertFalse(new SellIn(0).hasPassed());
    }

    @Test
    void hasPassedIsTrueForNegativeDays() {
        assertTrue(new SellIn(-1).hasPassed());
    }

    @Test
    void isBelowComparesWithLimit() {
        assertTrue(new SellIn(5).isBelow(new SellIn(6)));
        assertFalse(new SellIn(6).isBelow(new SellIn(6)));
    }
}