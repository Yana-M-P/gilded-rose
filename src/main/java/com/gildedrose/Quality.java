package com.gildedrose;

import java.util.Objects;

final class Quality {
    private static final int MINIMUM = 0;
    private static final int MAXIMUM = 50;

    private final int amount;

    Quality(int amount) {
        this.amount = amount;
    }

    Quality increase() {
        return new Quality(Math.min(MAXIMUM, amount + 1));
    }

    Quality decrease() {
        return new Quality(Math.max(MINIMUM, amount - 1));
    }

    Quality drop() {
        return new Quality(MINIMUM);
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof Quality)) {
            return false;
        }
        Quality that = (Quality) other;
        return amount == that.amount;
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount);
    }

    @Override
    public String toString() {
        return String.valueOf(amount);
    }
}