package com.gildedrose;

import java.util.Objects;

final class SellIn {
    private static final int LAST_DAY = 0;

    private final int days;

    SellIn(int days) {
        this.days = days;
    }

    SellIn passDay() {
        return new SellIn(days - 1);
    }

    boolean hasPassed() {
        return days < LAST_DAY;
    }

    boolean isBelow(SellIn limit) {
        return days < limit.days;
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof SellIn)) {
            return false;
        }
        SellIn that = (SellIn) other;
        return days == that.days;
    }

    @Override
    public int hashCode() {
        return Objects.hash(days);
    }

    @Override
    public String toString() {
        return String.valueOf(days);
    }
}