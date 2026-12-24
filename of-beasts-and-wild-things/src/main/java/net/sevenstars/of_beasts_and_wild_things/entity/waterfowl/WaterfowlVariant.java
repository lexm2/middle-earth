package net.sevenstars.of_beasts_and_wild_things.entity.waterfowl;

import net.minecraft.util.Identifier;
import net.sevenstars.of_beasts_and_wild_things.OfBeastsAndWildThings;

public enum WaterfowlVariant {
    MALLARD_DRAKE("duck", "mallard_drake"),
    MALLARD_HEN("duck", "mallard_hen"),
    WHITE_DUCK("duck", "white"),
    GREYLAG("goose", "greylag"),
    WHITE_GOOSE("goose", "white");

    public final Identifier texture;

    WaterfowlVariant(String species, String texture) {
        this.texture = OfBeastsAndWildThings.id("textures/entity/" + species + "/" + texture + ".png");
    }
}
