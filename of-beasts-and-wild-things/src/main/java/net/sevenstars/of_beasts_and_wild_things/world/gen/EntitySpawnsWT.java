package net.sevenstars.of_beasts_and_wild_things.world.gen;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnLocationTypes;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.world.Heightmap;
import net.minecraft.world.biome.Biome;
import net.sevenstars.of_beasts_and_wild_things.entity.EntitiesWT;
import net.sevenstars.of_beasts_and_wild_things.entity.bird.FlyingBirdEntity;
import net.sevenstars.of_beasts_and_wild_things.entity.swan.SwanEntity;
import net.sevenstars.of_beasts_and_wild_things.entity.waterfowl.WaterfowlEntity;
import net.sevenstars.of_beasts_and_wild_things.utils.BiomeTagsWT;

public class EntitySpawnsWT {
    public static void addSpawns() {
        add(EntitiesWT.SNAIL, BiomeTagsWT.SNAIL_SPAWNS, 40, 2, 5, AnimalEntity::isValidNaturalSpawn);
        add(EntitiesWT.PHEASANT, BiomeTagsWT.PHEASANT_SPAWNS, 50, 1, 3, AnimalEntity::isValidNaturalSpawn);
        add(EntitiesWT.DEER, BiomeTagsWT.DEER_SPAWNS, 50, 2, 6, AnimalEntity::isValidNaturalSpawn);
        add(EntitiesWT.DUCK, BiomeTagsWT.DUCK_SPAWNS, 8, 2, 4, WaterfowlEntity::canSpawn);
        add(EntitiesWT.GOOSE, BiomeTagsWT.GOOSE_SPAWNS, 5, 2, 4, WaterfowlEntity::canSpawn);
        // these only spawn in middle-earth's biomes, which list them themselves
        restrict(EntitiesWT.RAVEN, FlyingBirdEntity::canSpawn);
        restrict(EntitiesWT.THRUSH, FlyingBirdEntity::canSpawn);
        restrict(EntitiesWT.HERON, FlyingBirdEntity::canSpawn);
        // ON_GROUND would keep swans off ponds
        SpawnRestriction.register(EntitiesWT.SWAN, SpawnLocationTypes.UNRESTRICTED, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, SwanEntity::canSpawn);
    }

    private static <T extends AnimalEntity> void add(EntityType<T> type, TagKey<Biome> biomes, int weight, int minGroup, int maxGroup,
                                                     SpawnRestriction.SpawnPredicate<T> canSpawn) {
        BiomeModifications.addSpawn(BiomeSelectors.tag(biomes), type.getSpawnGroup(), type, weight, minGroup, maxGroup);
        restrict(type, canSpawn);
    }

    private static <T extends AnimalEntity> void restrict(EntityType<T> type, SpawnRestriction.SpawnPredicate<T> canSpawn) {
        SpawnRestriction.register(type, SpawnLocationTypes.ON_GROUND, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, canSpawn);
    }
}
