package com.gildedrose;

final class BackstagePassAging implements AgingRule {
    private static final SellIn TEN_DAYS_LEFT_LIMIT = new SellIn(11);
    private static final SellIn FIVE_DAYS_LEFT_LIMIT = new SellIn(6);

    @Override
    public Freshness age(Freshness freshness) {
        Freshness improved = improve(freshness);
        Freshness nextDay = improved.nextDay();
        return nextDay.isExpired() ? nextDay.spoil() : nextDay;
    }

    private Freshness improve(Freshness freshness) {
        Freshness improved = freshness.improve();
        Freshness improvedTwice = freshness.isSellInBelow(TEN_DAYS_LEFT_LIMIT) ? improved.improve() : improved;
        return freshness.isSellInBelow(FIVE_DAYS_LEFT_LIMIT) ? improvedTwice.improve() : improvedTwice;
    }
}