package net.sevenstars.of_beasts_and_wild_things.entity.raven;

import net.minecraft.util.Identifier;
import net.minecraft.util.collection.WeightedPool;
import net.minecraft.util.function.ValueLists;
import net.sevenstars.of_beasts_and_wild_things.OfBeastsAndWildThings;

import java.util.function.IntFunction;

public enum RavenVariant {
    // saved by ordinal, add new ones at the end
    DARK("raven"),
    BLACK("raven_black"),
    GREY("raven_grey"),
    BALD("raven_bald");

    private static final IntFunction<RavenVariant> BY_ID = ValueLists.createIndexToValueFunction(RavenVariant::ordinal, values(), ValueLists.OutOfBoundsHandling.ZERO);
    static final WeightedPool<RavenVariant> WEIGHTS = WeightedPool.<RavenVariant>builder()
            .add(DARK, 9)
            .add(BLACK, 8)
            .add(GREY, 2)
            .add(BALD, 1)
            .build();

    public final Identifier texture;

    RavenVariant(String texture) {
        this.texture = OfBeastsAndWildThings.id("textures/entity/raven/" + texture + ".png");
    }

    public static RavenVariant byId(int id) {
        return BY_ID.apply(id);
    }
}
