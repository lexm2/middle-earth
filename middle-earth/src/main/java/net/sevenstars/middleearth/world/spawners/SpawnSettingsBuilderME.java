package net.sevenstars.middleearth.world.spawners;

import net.sevenstars.middleearth.entity.EntitiesME;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.SpawnSettings;
import net.sevenstars.middleearth.world.biomes.BiomeKeyRegistryME;
import net.sevenstars.of_beasts_and_wild_things.entity.EntitiesWT;

import java.util.List;

public class SpawnSettingsBuilderME {
    public static void addRiverAnimals(SpawnSettings.Builder builder) {
        builder.spawn(SpawnGroup.WATER_AMBIENT,12,  new SpawnSettings.SpawnEntry(EntityType.SALMON, 1, 5));
    }
    public static void addOceanAnimals(SpawnSettings.Builder builder) {
        builder.spawn(SpawnGroup.WATER_AMBIENT, 10, new SpawnSettings.SpawnEntry(EntityType.COD, 1, 5));
        builder.spawn(SpawnGroup.WATER_CREATURE,6, new SpawnSettings.SpawnEntry(EntityType.SQUID, 1, 4));
        builder.spawn(SpawnGroup.WATER_CREATURE,4,  new SpawnSettings.SpawnEntry(EntityType.TURTLE, 1, 2));
        builder.spawn(SpawnGroup.WATER_CREATURE, 3, new SpawnSettings.SpawnEntry(EntityType.DOLPHIN, 1, 2));
    }

    public static void addColdWaterAnimals(SpawnSettings.Builder builder) {
        builder.spawn(SpawnGroup.WATER_AMBIENT,5, new SpawnSettings.SpawnEntry(EntityType.COD,  1, 5));
    }

    public static void addFarmAnimals(SpawnSettings.Builder builder) {
        builder.spawn(SpawnGroup.CREATURE, 12, new SpawnSettings.SpawnEntry(EntityType.SHEEP, 4, 4));
        builder.spawn(SpawnGroup.CREATURE, 10, new SpawnSettings.SpawnEntry(EntityType.PIG, 4, 4));
        builder.spawn(SpawnGroup.CREATURE, 10, new SpawnSettings.SpawnEntry(EntityType.CHICKEN, 4, 4));
        builder.spawn(SpawnGroup.CREATURE, 8, new SpawnSettings.SpawnEntry(EntityType.COW, 4, 4));
    }

    public static void addRareWarg(SpawnSettings.Builder builder){
        builder.spawn(SpawnGroup.CREATURE, 3,  new SpawnSettings.SpawnEntry(EntitiesME.WARG, 1, 3));
    }
    public static void addUncommonWarg(SpawnSettings.Builder builder){
        builder.spawn(SpawnGroup.CREATURE, 6,new SpawnSettings.SpawnEntry(EntitiesME.WARG,  1, 3));
    }

    public static void addRareStoneTroll(SpawnSettings.Builder builder){
        builder.spawn(SpawnGroup.MONSTER,3,  new SpawnSettings.SpawnEntry(EntitiesME.STONE_TROLL, 1, 2));
    }
    public static void addRareCaveTroll(SpawnSettings.Builder builder){
        builder.spawn(SpawnGroup.MONSTER,3,  new SpawnSettings.SpawnEntry(EntitiesME.CAVE_TROLL, 1, 1));
    }
    public static void addMirkwoodSpider(SpawnSettings.Builder builder){
        builder.spawn(SpawnGroup.CREATURE, 9, new SpawnSettings.SpawnEntry(EntitiesME.SHELOBITE_SCUTTLER, 2, 4));
    }
    public static void addRareMirkwoodSpider(SpawnSettings.Builder builder){
        builder.spawn(SpawnGroup.CREATURE, 5, new SpawnSettings.SpawnEntry(EntitiesME.SHELOBITE_SCUTTLER, 1, 2));
    }

    public static void addUncommonBats(SpawnSettings.Builder builder){
    builder.spawn(SpawnGroup.CREATURE, 8, new SpawnSettings.SpawnEntry(EntityType.BAT, 2, 4));
    }

    public static void addPlainsMobs(SpawnSettings.Builder builder) {
        addFarmAnimals(builder);
        builder.spawn(SpawnGroup.CREATURE, 5, new SpawnSettings.SpawnEntry(EntityType.HORSE, 2, 6));
        builder.spawn(SpawnGroup.CREATURE, 1, new SpawnSettings.SpawnEntry(EntityType.DONKEY, 1, 3));
    }

    public static void addRabbits(SpawnSettings.Builder builder) {
        builder.spawn(SpawnGroup.CREATURE,3,  new SpawnSettings.SpawnEntry(EntityType.RABBIT, 1, 5));
    }

    public static void addCats(SpawnSettings.Builder builder) {
        builder.spawn(SpawnGroup.CREATURE, 5, new SpawnSettings.SpawnEntry(EntityType.CAT, 1, 3));
    }
    public static void addWolves(SpawnSettings.Builder builder) {
        builder.spawn(SpawnGroup.CREATURE, 3, new SpawnSettings.SpawnEntry(EntityType.WOLF, 1, 3));
    }
    public static void addCommonWolves(SpawnSettings.Builder builder) {
        builder.spawn(SpawnGroup.CREATURE,8,  new SpawnSettings.SpawnEntry(EntityType.WOLF, 1, 3));
    }
    public static void addRareWolves(SpawnSettings.Builder builder) {
        builder.spawn(SpawnGroup.CREATURE, 1, new SpawnSettings.SpawnEntry(EntityType.WOLF, 1, 2));
    }

    public static void addMountainsMobs(SpawnSettings.Builder builder) {
        builder.spawn(SpawnGroup.CREATURE, 4, new SpawnSettings.SpawnEntry(EntityType.GOAT, 1, 3));
    }
    public static void addBroadhoofGoats(SpawnSettings.Builder builder) {
        builder.spawn(SpawnGroup.CREATURE, 4, new SpawnSettings.SpawnEntry(EntitiesME.BROADHOOF_GOAT, 1, 3));
    }

    public static void addNordicMobs(SpawnSettings.Builder builder) {
        builder.spawn(SpawnGroup.CREATURE,4, new SpawnSettings.SpawnEntry(EntityType.RABBIT, 2, 4));
        builder.spawn(SpawnGroup.CREATURE, 2, new SpawnSettings.SpawnEntry(EntityType.FOX,  1, 3));
    }

    public static void addForochelMobs(SpawnSettings.Builder builder) {
        builder.spawn(SpawnGroup.CREATURE, 2, new SpawnSettings.SpawnEntry(EntityType.FOX, 1, 3));
        builder.spawn(SpawnGroup.CREATURE, 1, new SpawnSettings.SpawnEntry(EntityType.POLAR_BEAR, 1, 2));
    }

    public static void addSwampMobs(SpawnSettings.Builder builder) {
        builder.spawn(SpawnGroup.CREATURE,8, new SpawnSettings.SpawnEntry(EntityType.FROG,  1, 4));
        builder.spawn(SpawnGroup.CREATURE, 10, new SpawnSettings.SpawnEntry(EntitiesWT.SNAIL, 1, 4));
    }

    public static void addRareSnails(SpawnSettings.Builder builder) {
        builder.spawn(SpawnGroup.CREATURE, 2,new SpawnSettings.SpawnEntry(EntitiesWT.SNAIL,  1, 3));
    }

    public static void addEriadorMobs(SpawnSettings.Builder builder) {
        addPlainsMobs(builder);
        addPheasant(builder);
    }

    public static void addArmadillo(SpawnSettings.Builder builder) {
        builder.spawn(SpawnGroup.CREATURE, 3, new SpawnSettings.SpawnEntry(EntityType.ARMADILLO, 1, 3));
    }
    public static void addHaradMobs(SpawnSettings.Builder builder) {
        builder.spawn(SpawnGroup.CREATURE,3,  new SpawnSettings.SpawnEntry(EntityType.RABBIT, 1, 4));
    }

    public static void addCamel(SpawnSettings.Builder builder) {
        builder.spawn(SpawnGroup.CREATURE,1, new SpawnSettings.SpawnEntry(EntityType.CAMEL, 1, 2));
    }

    public static void addLlama(SpawnSettings.Builder builder) {
        builder.spawn(SpawnGroup.CREATURE, 2, new SpawnSettings.SpawnEntry(EntityType.LLAMA, 1, 3));
    }

    public static void addPheasant(SpawnSettings.Builder builder) {
        builder.spawn(SpawnGroup.CREATURE, 6,new SpawnSettings.SpawnEntry(EntitiesWT.PHEASANT,  1, 2));
    }

    public static void addSwan(SpawnSettings.Builder builder) {
        builder.spawn(SpawnGroup.CREATURE, 7, new SpawnSettings.SpawnEntry(EntitiesWT.SWAN, 1, 3));
    }

    public static void addBirds(SpawnSettings.Builder builder, RegistryKey<Biome> biome) {
        var duckBiomes = List.of(
                BiomeKeyRegistryME.RIVER, BiomeKeyRegistryME.GREAT_RIVER, BiomeKeyRegistryME.POND,
                BiomeKeyRegistryME.LONG_LAKE_SHORES, BiomeKeyRegistryME.LONG_MARSHES, BiomeKeyRegistryME.DALE_RIVERSIDE,
                BiomeKeyRegistryME.ANDUIN_VALES, BiomeKeyRegistryME.ANORIEN_RIVERSIDE, BiomeKeyRegistryME.NINDALF,
                BiomeKeyRegistryME.ETHIR_ANDUIN, BiomeKeyRegistryME.ETHIR_ANDUIN_RIVER_DELTA, BiomeKeyRegistryME.NEN_HITHOEL_SHORES,
                BiomeKeyRegistryME.SARN_GEBIR_SHORES, BiomeKeyRegistryME.SHIRE, BiomeKeyRegistryME.SHIRE_EDGE,
                BiomeKeyRegistryME.SHIRE_HILLS);
        var gooseBiomes = List.of(
                BiomeKeyRegistryME.GREAT_RIVER, BiomeKeyRegistryME.LONG_LAKE_SHORES, BiomeKeyRegistryME.LONG_MARSHES,
                BiomeKeyRegistryME.DALE_RIVERSIDE, BiomeKeyRegistryME.ANDUIN_VALES, BiomeKeyRegistryME.NINDALF,
                BiomeKeyRegistryME.ETHIR_ANDUIN, BiomeKeyRegistryME.SHIRE, BiomeKeyRegistryME.SHIRE_EDGE,
                BiomeKeyRegistryME.SHIRE_HILLS);
        var ravenBiomes = List.of(
                BiomeKeyRegistryME.DALE, BiomeKeyRegistryME.DALE_MEADOW, BiomeKeyRegistryME.LONELY_MOUNTAIN_FOOTHILLS,
                BiomeKeyRegistryME.LONELY_MOUNTAIN_BASE, BiomeKeyRegistryME.BROWN_LANDS);
        var thrushBiomes = List.of(
                BiomeKeyRegistryME.DALE, BiomeKeyRegistryME.DALE_MEADOW, BiomeKeyRegistryME.DALE_FOREST,
                BiomeKeyRegistryME.LONELY_MOUNTAIN_FOOTHILLS);
        var heronBiomes = List.of(
                BiomeKeyRegistryME.RIVER_RUNNING, BiomeKeyRegistryME.LONG_LAKE_SHORES, BiomeKeyRegistryME.LONG_MARSHES,
                BiomeKeyRegistryME.DALE_RIVERSIDE, BiomeKeyRegistryME.ANDUIN_VALES);

        if (duckBiomes.contains(biome)) {
            builder.spawn(SpawnGroup.CREATURE, 8, new SpawnSettings.SpawnEntry(EntitiesWT.DUCK, 2, 4));
        }
        if (gooseBiomes.contains(biome)) {
            builder.spawn(SpawnGroup.CREATURE, 5, new SpawnSettings.SpawnEntry(EntitiesWT.GOOSE, 2, 4));
        }
        if (ravenBiomes.contains(biome)) {
            builder.spawn(SpawnGroup.CREATURE, 3, new SpawnSettings.SpawnEntry(EntitiesWT.RAVEN, 1, 3));
        }
        if (thrushBiomes.contains(biome)) {
            builder.spawn(SpawnGroup.CREATURE, 2, new SpawnSettings.SpawnEntry(EntitiesWT.THRUSH, 1, 1));
        }
        if (heronBiomes.contains(biome)) {
            builder.spawn(SpawnGroup.CREATURE, 3, new SpawnSettings.SpawnEntry(EntitiesWT.HERON, 1, 1));
        }
    }

    // For biomes that are mostly water. Many tries fail there, so new chunks get twice the usual tries
    public static void addWaterSwans(SpawnSettings.Builder builder) {
        builder.creatureSpawnProbability(0.2F);
        builder.spawn(SpawnGroup.CREATURE, 38, new SpawnSettings.SpawnEntry(EntitiesWT.SWAN, 2, 4));
    }

    // Half as many as at other water. Smaller groups, as less weight would give other animals more
    public static void addPondSwans(SpawnSettings.Builder builder) {
        builder.creatureSpawnProbability(0.2F);
        builder.spawn(SpawnGroup.CREATURE, 38, new SpawnSettings.SpawnEntry(EntitiesWT.SWAN, 1, 2));
    }

    public static void addDeer(SpawnSettings.Builder builder) {
        builder.spawn(SpawnGroup.CREATURE, 10, new SpawnSettings.SpawnEntry(EntitiesWT.DEER, 1, 4));
    }

    public static void addNpcs(SpawnSettings.Builder spawnSettings) {
        spawnSettings.spawn(SpawnGroup.MONSTER, 3, new SpawnSettings.SpawnEntry(EntitiesME.NPC, 1, 1));
    }

    public static void addGreatHorn(SpawnSettings.Builder builder) {
        builder.spawn(SpawnGroup.CREATURE, 5, new SpawnSettings.SpawnEntry(EntitiesME.GREAT_HORN, 1, 2));
    }
}
