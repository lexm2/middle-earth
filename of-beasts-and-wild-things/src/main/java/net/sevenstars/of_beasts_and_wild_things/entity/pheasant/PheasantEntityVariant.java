package net.sevenstars.of_beasts_and_wild_things.entity.pheasant;

import net.minecraft.util.function.ValueLists;

import java.util.function.IntFunction;

public enum PheasantEntityVariant {
    // saved by ordinal, add new ones at the end
    MALE,
    FEMALE;

    private static final IntFunction<PheasantEntityVariant> BY_ID = ValueLists.createIndexToValueFunction(PheasantEntityVariant::ordinal, values(), ValueLists.OutOfBoundsHandling.WRAP);

    public static PheasantEntityVariant byId(int id) {
        return BY_ID.apply(id);
    }
}
