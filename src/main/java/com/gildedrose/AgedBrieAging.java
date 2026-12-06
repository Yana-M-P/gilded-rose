package com.gildedrose;

final class AgedBrieAging implements AgingRule {

    @Override
    public Freshness age(Freshness freshness) {
        Freshness nextDay = freshness.nextDay();
        Freshness improved = nextDay.improve();
        return nextDay.isExpired() ? improved.improve() : improved;
    }
}