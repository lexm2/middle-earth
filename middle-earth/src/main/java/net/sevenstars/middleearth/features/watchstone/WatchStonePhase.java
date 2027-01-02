package net.sevenstars.middleearth.features.watchstone;

import net.minecraft.util.StringIdentifiable;

// In the order they are carved
public enum WatchStonePhase implements StringIdentifiable {
    BOULDER("boulder"),
    SHAPED("shaped"),
    BODY("body"),
    // A plain statue, and it can stay one
    FIGURE("figure"),
    ASLEEP("asleep"),
    BROKEN("broken");

    private final String name;

    WatchStonePhase(String name) {
        this.name = name;
    }

    public boolean isUnfinished() {
        return compareTo(FIGURE) < 0;
    }

    public boolean hasHearts() {
        return this == ASLEEP || this == BROKEN;
    }

    // Still has the lower of its two blocks
    public boolean standsInBlock() {
        return this == BOULDER || this == SHAPED;
    }

    // Only for an unfinished one
    WatchStonePhase carveNext() {
        return values()[ordinal() + 1];
    }

    @Override
    public String asString() {
        return name;
    }
}
