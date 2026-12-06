package com.gildedrose;

public final class Item {
    private final ItemName name;
    private Freshness freshness;

    public Item(String name, int sellIn, int quality) {
        this(new ItemName(name), new Freshness(new SellIn(sellIn), new Quality(quality)));
    }

    Item(ItemName name, Freshness freshness) {
        this.name = name;
        this.freshness = freshness;
    }

    void age(AgingRules rules) {
        AgingRule rule = rules.ruleFor(name);
        freshness = rule.age(freshness);
    }

    @Override
    public String toString() {
        return name + ", " + freshness;
    }
}