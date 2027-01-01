package net.sevenstars.of_beasts_and_wild_things.utils;

import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.world.biome.Biome;
import net.sevenstars.of_beasts_and_wild_things.OfBeastsAndWildThings;

public class BiomeTagsWT {
    public static TagKey<Biome> SNAIL_SPAWNS = TagKey.of(RegistryKeys.BIOME, OfBeastsAndWildThings.id("snail_spawns"));
    public static TagKey<Biome> PHEASANT_SPAWNS = TagKey.of(RegistryKeys.BIOME, OfBeastsAndWildThings.id("pheasant_spawns"));
    public static TagKey<Biome> DEER_SPAWNS = TagKey.of(RegistryKeys.BIOME, OfBeastsAndWildThings.id("deer_spawns"));
    public static TagKey<Biome> DUCK_SPAWNS = TagKey.of(RegistryKeys.BIOME, OfBeastsAndWildThings.id("duck_spawns"));
    public static TagKey<Biome> GOOSE_SPAWNS = TagKey.of(RegistryKeys.BIOME, OfBeastsAndWildThings.id("goose_spawns"));
    // these three are filled by middle-earth
    public static TagKey<Biome> RAVEN_SPAWNS = TagKey.of(RegistryKeys.BIOME, OfBeastsAndWildThings.id("raven_spawns"));
    public static TagKey<Biome> THRUSH_SPAWNS = TagKey.of(RegistryKeys.BIOME, OfBeastsAndWildThings.id("thrush_spawns"));
    public static TagKey<Biome> HERON_SPAWNS = TagKey.of(RegistryKeys.BIOME, OfBeastsAndWildThings.id("heron_spawns"));
    // where ducks and geese are the white farm kind, filled by middle-earth
    public static TagKey<Biome> SPAWNS_FARM_FOWL = TagKey.of(RegistryKeys.BIOME, OfBeastsAndWildThings.id("spawns_farm_fowl"));
    public static TagKey<Biome> DARK_CAVE_ANIMAL_SPAWNS = TagKey.of(RegistryKeys.BIOME, OfBeastsAndWildThings.id("dark_cave_animal_spawns"));
}
