package com.gildedrose;

public final class GildedRose {
    private final Item[] items;
    private final AgingRules rules;

    public GildedRose(Item[] items) {
        this.items = items;
        this.rules = AgingRules.standard();
    }

    public void updateQuality() {
        for (Item item : items) {
            item.age(rules);
        }
    }
}