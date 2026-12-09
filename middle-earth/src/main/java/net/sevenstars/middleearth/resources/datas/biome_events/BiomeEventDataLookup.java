package net.sevenstars.middleearth.resources.datas.biome_events;

import net.minecraft.entity.EntityType;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.biome.Biome;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.registries.DynamicRegistriesME;
import net.sevenstars.middleearth.resources.datas.biome_events.data.WildSpawnEventData;
import org.jspecify.annotations.Nullable;

import java.util.Optional;


public class BiomeEventDataLookup {
    private static @Nullable BiomeEventData data(ServerWorld world, RegistryEntry<Biome> biome) {
        return world.getRegistryManager().getOrThrow(DynamicRegistriesME.BIOME_EVENT).getEntry(MiddleEarth.ofId(biome.getIdAsString())).map(RegistryEntry::value).orElse(null);
    }

    public static boolean canEntitySpawn(ServerWorld world, RegistryEntry<Biome> biome, BlockPos pos, EntityType<?> type, Random random) {
        BiomeEventData data = data(world, biome);
        return data == null || data.canSpawn(type, world, pos, random);
    }

    public static Optional<WildSpawnEventData> pickNpc(ServerWorld world, RegistryEntry<Biome> biome, BlockPos pos, Random random) {
        BiomeEventData data = data(world, biome);
        return data == null ? Optional.empty() : data.pickNpc(world, pos, random);
    }
}
