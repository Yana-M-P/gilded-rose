package com.gildedrose;

class GildedRose {
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final int MINIMUM_QUALITY = 0;
    private static final int MAXIMUM_QUALITY = 50;
    private static final int DOUBLE_INCREASE_SELL_IN_LIMIT = 11;
    private static final int TRIPLE_INCREASE_SELL_IN_LIMIT = 6;

    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            updateItem(item);
        }
    }

    private void updateItem(Item item) {
        if (item.name.equals(SULFURAS)) {
            return;
        }
        if (item.name.equals(AGED_BRIE)) {
            updateAgedBrie(item);
            return;
        }
        if (item.name.equals(BACKSTAGE_PASS)) {
            updateBackstagePass(item);
            return;
        }
        updateRegularItem(item);
    }

    private void updateRegularItem(Item item) {
        item.sellIn = item.sellIn - 1;
        decreaseQuality(item);
        if (item.sellIn < 0) {
            decreaseQuality(item);
        }
    }

    private void updateAgedBrie(Item item) {
        item.sellIn = item.sellIn - 1;
        increaseQuality(item);
        if (item.sellIn < 0) {
            increaseQuality(item);
        }
    }

    private void updateBackstagePass(Item item) {
        increaseQuality(item);
        if (item.sellIn < DOUBLE_INCREASE_SELL_IN_LIMIT) {
            increaseQuality(item);
        }
        if (item.sellIn < TRIPLE_INCREASE_SELL_IN_LIMIT) {
            increaseQuality(item);
        }
        item.sellIn = item.sellIn - 1;
        if (item.sellIn < 0) {
            item.quality = MINIMUM_QUALITY;
        }
    }

    private void increaseQuality(Item item) {
        item.quality = Math.min(MAXIMUM_QUALITY, item.quality + 1);
    }

    private void decreaseQuality(Item item) {
        item.quality = Math.max(MINIMUM_QUALITY, item.quality - 1);
    }
}
