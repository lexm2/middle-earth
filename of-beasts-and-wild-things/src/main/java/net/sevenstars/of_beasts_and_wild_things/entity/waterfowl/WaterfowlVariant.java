package net.sevenstars.of_beasts_and_wild_things.entity.waterfowl;

import net.minecraft.util.Identifier;
import net.sevenstars.of_beasts_and_wild_things.OfBeastsAndWildThings;

public enum WaterfowlVariant {
    MALLARD_DRAKE("duck", "mallard_drake", false),
    MALLARD_HEN("duck", "mallard_hen", false),
    WHITE_DUCK("duck", "white", true),
    GREYLAG("goose", "greylag", false),
    WHITE_GOOSE("goose", "white", true);

    public final Identifier texture;
    final boolean farm;

    WaterfowlVariant(String species, String texture, boolean farm) {
        this.texture = OfBeastsAndWildThings.id("textures/entity/" + species + "/" + texture + ".png");
        this.farm = farm;
    }
}
