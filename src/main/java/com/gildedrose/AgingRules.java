package com.gildedrose;

import java.util.HashMap;
import java.util.Map;

final class AgingRules {
    private static final AgingRule REGULAR = new RegularAging();

    private final Map<ItemName, AgingRule> rules;

    AgingRules(Map<ItemName, AgingRule> rules) {
        this.rules = rules;
    }

    static AgingRules standard() {
        Map<ItemName, AgingRule> rules = new HashMap<>();
        rules.put(new ItemName("Aged Brie"), new AgedBrieAging());
        rules.put(new ItemName("Backstage passes to a TAFKAL80ETC concert"), new BackstagePassAging());
        rules.put(new ItemName("Sulfuras, Hand of Ragnaros"), new LegendaryAging());
        return new AgingRules(rules);
    }

    AgingRule ruleFor(ItemName name) {
        return rules.getOrDefault(name, REGULAR);
    }
}