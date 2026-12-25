package net.sevenstars.of_beasts_and_wild_things.utils;

import net.minecraft.entity.EntityType;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.sevenstars.of_beasts_and_wild_things.OfBeastsAndWildThings;

public class EntityTypeTagsWT {
    // birds flee these like they flee players, middle-earth adds its own
    public static final TagKey<EntityType<?>> PREDATORS = TagKey.of(RegistryKeys.ENTITY_TYPE, OfBeastsAndWildThings.id("predators"));
}
