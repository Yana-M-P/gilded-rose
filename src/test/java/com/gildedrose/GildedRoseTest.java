package com.gildedrose;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class GildedRoseTest {

    @ParameterizedTest(name = "{0}: ({1},{2}) -> ({3},{4})")
    @CsvSource({
        // звичайний товар
        "'+5 Dexterity Vest', 10, 20, 9, 19",
        "'+5 Dexterity Vest', 0, 20, -1, 18",
        "'+5 Dexterity Vest', 5, 0, 4, 0",
        "'+5 Dexterity Vest', 0, 1, -1, 0",
        // Aged Brie
        "'Aged Brie', 5, 10, 4, 11",
        "'Aged Brie', 5, 50, 4, 50",
        "'Aged Brie', 0, 10, -1, 12",
        "'Aged Brie', 0, 49, -1, 50",
        // Backstage passes
        "'Backstage passes to a TAFKAL80ETC concert', 15, 20, 14, 21",
        "'Backstage passes to a TAFKAL80ETC concert', 10, 20, 9, 22",
        "'Backstage passes to a TAFKAL80ETC concert', 5, 20, 4, 23",
        "'Backstage passes to a TAFKAL80ETC concert', 0, 20, -1, 0",
        "'Backstage passes to a TAFKAL80ETC concert', 10, 49, 9, 50",
        "'Backstage passes to a TAFKAL80ETC concert', 5, 48, 4, 50",
        // Sulfuras
        "'Sulfuras, Hand of Ragnaros', 0, 80, 0, 80",
        "'Sulfuras, Hand of Ragnaros', -1, 80, -1, 80",
        "'Sulfuras, Hand of Ragnaros', 5, 80, 5, 80"
    })
    void updatesQualityAndSellInAfterOneDay(String name, int sellIn, int quality,
                                            int expectedSellIn, int expectedQuality) {
        Item item = new Item(name, sellIn, quality);
        GildedRose shop = new GildedRose(new Item[] {item});

        shop.updateQuality();

        assertEquals(name + ", " + expectedSellIn + ", " + expectedQuality, item.toString());
    }
}