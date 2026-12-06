package com.gildedrose;

final class LegendaryAging implements AgingRule {

    @Override
    public Freshness age(Freshness freshness) {
        return freshness;
    }
}