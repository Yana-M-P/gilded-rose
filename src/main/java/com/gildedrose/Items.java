package com.gildedrose;

import java.util.Arrays;
import java.util.List;

final class Items {
    private final List<Item> items;

    Items(Item[] items) {
        this.items = Arrays.asList(items);
    }

    void ageAll(AgingRules rules) {
        for (Item item : items) {
            item.age(rules);
        }
    }

    @Override
    public String toString() {
        return items.toString();
    }
}