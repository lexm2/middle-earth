package net.sevenstars.of_beasts_and_wild_things.entity.swan;

import net.minecraft.util.function.ValueLists;

import java.util.function.IntFunction;

public enum SwanEntityVariant {
    // saved by ordinal, add new ones at the end
    WHITE,
    BLACK,
    TRUMPETER,
    WHOOPER;

    private static final IntFunction<SwanEntityVariant> BY_ID = ValueLists.createIndexToValueFunction(SwanEntityVariant::ordinal, values(), ValueLists.OutOfBoundsHandling.WRAP);

    public static SwanEntityVariant byId(int id) {
        return BY_ID.apply(id);
    }
}
