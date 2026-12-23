package net.sevenstars.middleearth.registries.content.biomevents;

import net.minecraft.registry.*;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.Biome;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.registries.DynamicRegistriesME;
import net.sevenstars.middleearth.registries.content.biomevents.pools.*;
import net.sevenstars.middleearth.resources.datas.biome_events.BiomeEventData;
import net.sevenstars.middleearth.world.biomes.BiomeKeyRegistryME;

import java.util.HashMap;
import java.util.Map;

public class BiomeEventRegistry {
    public final static RegistryKey<BiomeEventData> DEFAULT = of(MiddleEarth.id("default"));

    public static void bootstrap(Registerable<BiomeEventData> context) {
        RegistryEntryLookup<BiomeEventData> lookup = context.getRegistryLookup(DynamicRegistriesME.BIOME_EVENT);

        Map<RegistryKey<Biome>, BiomeEventData> pools = new HashMap<>();
        assign(pools, GenericHostilesBiomeEventPool.CAVE,
                BiomeKeyRegistryME.BASIC_CAVE, BiomeKeyRegistryME.LUSH_CAVE, BiomeKeyRegistryME.DRIPSTONE_CAVE,
                BiomeKeyRegistryME.DOLOMITE_CAVE, BiomeKeyRegistryME.GALONN_CAVE, BiomeKeyRegistryME.GILDED_CAVE,
                BiomeKeyRegistryME.IZHERABAN_CAVE, BiomeKeyRegistryME.LIMESTONE_CAVE, BiomeKeyRegistryME.MOUNTAIN_CAVE,
                BiomeKeyRegistryME.MUD_CAVE, BiomeKeyRegistryME.FUNGUS_CAVE, BiomeKeyRegistryME.BASALT_CAVE,
                BiomeKeyRegistryME.MAGMA_CAVE, BiomeKeyRegistryME.MITHRIL_CAVE, BiomeKeyRegistryME.DRY_CAVE,
                BiomeKeyRegistryME.ICE_CAVE);
        assign(pools, TrollShawBiomeEventPool.TROLLSHAWS, BiomeKeyRegistryME.TROLLSHAWS);
        assign(pools, MordorBiomeEventPool.DEFAULT,
                BiomeKeyRegistryME.MORDOR, BiomeKeyRegistryME.MORDOR_HILL, BiomeKeyRegistryME.MORDOR_WASTES,
                BiomeKeyRegistryME.GORGOROTH, BiomeKeyRegistryME.GORGOROTH_DELTA, BiomeKeyRegistryME.UDUN,
                BiomeKeyRegistryME.MORGUL_VALE, BiomeKeyRegistryME.TOROGWAITH);

        DynamicRegistriesME.register(context, lookup, DEFAULT, BiomeEventData.EMPTY);
        BiomeKeyRegistryME.ALL.forEach(biome -> DynamicRegistriesME.register(context, lookup,
                of(biome.getValue()), pools.getOrDefault(biome, BiomeEventData.EMPTY)));
    }

    @SafeVarargs
    private static void assign(Map<RegistryKey<Biome>, BiomeEventData> pools, BiomeEventData data, RegistryKey<Biome>... biomes) {
        for(RegistryKey<Biome> biome : biomes) pools.put(biome, data);
    }

    private static RegistryKey<BiomeEventData> of(Identifier id) {
        return DynamicRegistriesME.of(DynamicRegistriesME.BIOME_EVENT, id);
    }
}
