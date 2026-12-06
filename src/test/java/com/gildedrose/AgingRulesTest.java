package com.gildedrose;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AgingRulesTest {
    private final AgingRules rules = AgingRules.standard();

    private static Freshness freshness(int sellIn, int quality) {
        return new Freshness(new SellIn(sellIn), new Quality(quality));
    }

    private Freshness age(String name, Freshness freshness) {
        AgingRule rule = rules.ruleFor(new ItemName(name));
        return rule.age(freshness);
    }

    @Test
    void regularItemDegradesTwiceAfterSellDate() {
        assertEquals(freshness(-1, 8), age("Vest", freshness(0, 10)));
    }

    @Test
    void agedBrieImprovesOverTime() {
        assertEquals(freshness(4, 11), age("Aged Brie", freshness(5, 10)));
    }

    @Test
    void backstagePassImprovesByThreeWhenFiveDaysLeft() {
        String pass = "Backstage passes to a TAFKAL80ETC concert";
        assertEquals(freshness(4, 23), age(pass, freshness(5, 20)));
    }

    @Test
    void backstagePassIsWorthlessAfterConcert() {
        String pass = "Backstage passes to a TAFKAL80ETC concert";
        assertEquals(freshness(-1, 0), age(pass, freshness(0, 20)));
    }

    @Test
    void sulfurasNeverChanges() {
        String sulfuras = "Sulfuras, Hand of Ragnaros";
        assertEquals(freshness(0, 80), age(sulfuras, freshness(0, 80)));
    }
}