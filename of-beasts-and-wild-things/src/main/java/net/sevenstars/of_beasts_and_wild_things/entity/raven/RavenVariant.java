package net.sevenstars.of_beasts_and_wild_things.entity.raven;

import net.minecraft.util.Identifier;
import net.minecraft.util.function.ValueLists;
import net.minecraft.util.math.random.Random;
import net.sevenstars.of_beasts_and_wild_things.OfBeastsAndWildThings;

import java.util.function.IntFunction;

public enum RavenVariant {
    DARK("raven"),
    BLACK("raven_black"),
    GREY("raven_grey"),
    BALD("raven_bald");

    private static final IntFunction<RavenVariant> BY_ID = ValueLists.createIndexToValueFunction(RavenVariant::ordinal, values(), ValueLists.OutOfBoundsHandling.ZERO);

    public final Identifier texture;

    RavenVariant(String texture) {
        this.texture = OfBeastsAndWildThings.id("textures/entity/raven/" + texture + ".png");
    }

    public static RavenVariant byId(int id) {
        return BY_ID.apply(id);
    }

    // mostly dark or black, few grey, the odd bald one
    static RavenVariant random(Random random) {
        int roll = random.nextInt(20);
        return roll < 9 ? DARK : roll < 17 ? BLACK : roll < 19 ? GREY : BALD;
    }
}
