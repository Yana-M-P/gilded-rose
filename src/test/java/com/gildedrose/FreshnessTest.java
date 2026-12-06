package com.gildedrose;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FreshnessTest {

    private static Freshness freshness(int sellIn, int quality) {
        return new Freshness(new SellIn(sellIn), new Quality(quality));
    }

    @Test
    void nextDayOnlyChangesSellIn() {
        assertEquals(freshness(4, 10), freshness(5, 10).nextDay());
    }

    @Test
    void improveOnlyChangesQuality() {
        assertEquals(freshness(5, 11), freshness(5, 10).improve());
    }

    @Test
    void degradeOnlyChangesQuality() {
        assertEquals(freshness(5, 9), freshness(5, 10).degrade());
    }

    @Test
    void spoilDropsQualityToZero() {
        assertEquals(freshness(5, 0), freshness(5, 10).spoil());
    }

    @Test
    void isExpiredWhenSellInIsNegative() {
        assertTrue(freshness(-1, 10).isExpired());
        assertFalse(freshness(0, 10).isExpired());
    }

    @Test
    void toStringMatchesLegacyFormat() {
        assertEquals("5, 10", freshness(5, 10).toString());
    }
}