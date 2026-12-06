package com.gildedrose;

final class RegularAging implements AgingRule {

    @Override
    public Freshness age(Freshness freshness) {
        Freshness nextDay = freshness.nextDay();
        Freshness degraded = nextDay.degrade();
        return nextDay.isExpired() ? degraded.degrade() : degraded;
    }
}