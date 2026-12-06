package com.gildedrose;

public final class GildedRose {
    private final Items items;
    private final AgingRules rules;

    public GildedRose(Item[] items) {
        this.items = new Items(items);
        this.rules = AgingRules.standard();
    }

    public void updateQuality() {
        items.ageAll(rules);
    }

    @Override
    public String toString() {
        return items.toString();
    }
}