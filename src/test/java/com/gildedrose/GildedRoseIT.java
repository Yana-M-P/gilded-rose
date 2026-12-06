package com.gildedrose;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GildedRoseIT {

    @Test
    void shopStateAfterThreeDays() {
        Item vest = new Item("+5 Dexterity Vest", 10, 20);
        Item brie = new Item("Aged Brie", 2, 0);
        Item sulfuras = new Item("Sulfuras, Hand of Ragnaros", 0, 80);
        Item pass = new Item("Backstage passes to a TAFKAL80ETC concert", 11, 20);
        GildedRose shop = new GildedRose(new Item[] {vest, brie, sulfuras, pass});

        for (int day = 0; day < 3; day++) {
            shop.updateQuality();
        }

        assertEquals("+5 Dexterity Vest, 7, 17", vest.toString());
        assertEquals("Aged Brie, -1, 4", brie.toString());
        assertEquals("Sulfuras, Hand of Ragnaros, 0, 80", sulfuras.toString());
        assertEquals("Backstage passes to a TAFKAL80ETC concert, 8, 25", pass.toString());
    }
}