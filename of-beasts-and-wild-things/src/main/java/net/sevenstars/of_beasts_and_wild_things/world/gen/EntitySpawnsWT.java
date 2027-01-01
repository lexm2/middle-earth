package net.sevenstars.of_beasts_and_wild_things.world.gen;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnLocationTypes;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.biome.Biome;
import net.sevenstars.of_beasts_and_wild_things.OfBeastsAndWildThings;
import net.sevenstars.of_beasts_and_wild_things.entity.EntitiesWT;
import net.sevenstars.of_beasts_and_wild_things.entity.bird.FlyingBirdEntity;
import net.sevenstars.of_beasts_and_wild_things.entity.swan.SwanEntity;
import net.sevenstars.of_beasts_and_wild_things.entity.waterfowl.WaterfowlEntity;
import net.sevenstars.of_beasts_and_wild_things.utils.BiomeTagsWT;

public class EntitySpawnsWT {
    private static final TagKey<Block> CAVE_ANIMALS_SPAWNABLE_ON = TagKey.of(RegistryKeys.BLOCK, OfBeastsAndWildThings.id("cave_animals_spawnable_on"));

    public static void addSpawns() {
        add(EntitiesWT.SNAIL, BiomeTagsWT.SNAIL_SPAWNS, 40, 2, 5, (type, world, reason, pos, random) ->
                AnimalEntity.isValidNaturalSpawn(type, world, reason, pos, random) || canSpawnInDarkCave(world, pos, random));
        add(EntitiesWT.PHEASANT, BiomeTagsWT.PHEASANT_SPAWNS, 50, 1, 3, AnimalEntity::isValidNaturalSpawn);
        add(EntitiesWT.DEER, BiomeTagsWT.DEER_SPAWNS, 50, 2, 6, AnimalEntity::isValidNaturalSpawn);
        add(EntitiesWT.DUCK, BiomeTagsWT.DUCK_SPAWNS, 8, 2, 4, WaterfowlEntity::canSpawn);
        add(EntitiesWT.GOOSE, BiomeTagsWT.GOOSE_SPAWNS, 5, 2, 4, WaterfowlEntity::canSpawn);
        add(EntitiesWT.RAVEN, BiomeTagsWT.RAVEN_SPAWNS, 3, 1, 3, FlyingBirdEntity::canSpawn);
        add(EntitiesWT.THRUSH, BiomeTagsWT.THRUSH_SPAWNS, 2, 1, 1, FlyingBirdEntity::canSpawn);
        add(EntitiesWT.HERON, BiomeTagsWT.HERON_SPAWNS, 3, 1, 1, FlyingBirdEntity::canSpawn);
        // only spawns in middle-earth's biomes, which list it themselves as its weight differs
        restrict(EntitiesWT.SWAN, SwanEntity::canSpawn);
    }

    private static <T extends AnimalEntity> void add(EntityType<T> type, TagKey<Biome> biomes, int weight, int minGroup, int maxGroup,
                                                     SpawnRestriction.SpawnPredicate<T> canSpawn) {
        BiomeModifications.addSpawn(BiomeSelectors.tag(biomes), type.getSpawnGroup(), type, weight, minGroup, maxGroup);
        restrict(type, canSpawn);
    }

    private static <T extends AnimalEntity> void restrict(EntityType<T> type, SpawnRestriction.SpawnPredicate<T> canSpawn) {
        SpawnRestriction.register(type, SpawnLocationTypes.ON_GROUND, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, canSpawn);
    }

    // Snails and frogs need light everywhere else
    public static boolean isDarkCaveFloor(WorldAccess world, BlockPos pos) {
        return world.getBlockState(pos.down()).isIn(CAVE_ANIMALS_SPAWNABLE_ON) && world.getBiome(pos).isIn(BiomeTagsWT.DARK_CAVE_ANIMAL_SPAWNS);
    }

    // 1 in 10, or they fill the animal limit and few animals spawn on the surface
    public static boolean canSpawnInDarkCave(WorldAccess world, BlockPos pos, Random random) {
        return isDarkCaveFloor(world, pos) && random.nextInt(10) == 0;
    }
}
