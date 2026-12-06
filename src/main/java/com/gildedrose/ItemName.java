package com.gildedrose;

import java.util.Objects;

final class ItemName {
    private final String text;

    ItemName(String text) {
        this.text = text;
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof ItemName)) {
            return false;
        }
        ItemName that = (ItemName) other;
        return text.equals(that.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(text);
    }

    @Override
    public String toString() {
        return text;
    }
}