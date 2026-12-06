package com.gildedrose;

import java.util.Objects;

final class Freshness {
    private final SellIn sellIn;
    private final Quality quality;

    Freshness(SellIn sellIn, Quality quality) {
        this.sellIn = sellIn;
        this.quality = quality;
    }

    Freshness nextDay() {
        return new Freshness(sellIn.passDay(), quality);
    }

    Freshness improve() {
        return new Freshness(sellIn, quality.increase());
    }

    Freshness degrade() {
        return new Freshness(sellIn, quality.decrease());
    }

    Freshness spoil() {
        return new Freshness(sellIn, quality.drop());
    }

    boolean isExpired() {
        return sellIn.hasPassed();
    }

    boolean isSellInBelow(SellIn limit) {
        return sellIn.isBelow(limit);
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof Freshness)) {
            return false;
        }
        Freshness that = (Freshness) other;
        return sellIn.equals(that.sellIn) && quality.equals(that.quality);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sellIn, quality);
    }

    @Override
    public String toString() {
        return sellIn + ", " + quality;
    }
}