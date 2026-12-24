package net.sevenstars.of_beasts_and_wild_things.entity.waterfowl;

import com.mojang.serialization.Codec;
import net.minecraft.util.Identifier;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import net.sevenstars.of_beasts_and_wild_things.OfBeastsAndWildThings;

import java.util.Locale;
import java.util.function.IntFunction;

public enum WaterfowlVariant implements StringIdentifiable {
    MALLARD_DRAKE("duck", "mallard_drake"),
    MALLARD_HEN("duck", "mallard_hen"),
    WHITE_DUCK("duck", "white"),
    GREYLAG("goose", "greylag"),
    WHITE_GOOSE("goose", "white");

    public static final Codec<WaterfowlVariant> CODEC = StringIdentifiable.createCodec(WaterfowlVariant::values);
    private static final IntFunction<WaterfowlVariant> BY_ID = ValueLists.createIndexToValueFunction(WaterfowlVariant::ordinal, values(), ValueLists.OutOfBoundsHandling.ZERO);

    public final Identifier texture;
    private final String name;

    WaterfowlVariant(String species, String texture) {
        this.texture = OfBeastsAndWildThings.id("textures/entity/" + species + "/" + texture + ".png");
        this.name = this.name().toLowerCase(Locale.ROOT);
    }

    static WaterfowlVariant byId(int id) {
        return BY_ID.apply(id);
    }

    @Override
    public String asString() {
        return this.name;
    }
}
