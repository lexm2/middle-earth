package net.sevenstars.middleearth.features.npcs.texturepresets;

import net.minecraft.registry.RegistryKey;
import net.minecraft.util.collection.WeightedPool;
import net.sevenstars.middleearth.resources.datas.common.EntityCategories;

import java.util.Map;

@FunctionalInterface
public interface PresetRegistrar {
    void define(RegistryKey<TexturePresetDataPool> key, TexturePresetDataPool pool);

    default void males(RegistryKey<TexturePresetDataPool> key, TexturePreset shared, WeightedPool<TexturePreset> males) {
        define(key, TexturePresetDataPool.build(shared, Map.of(EntityCategories.MALE, males)));
    }

    default void males(RegistryKey<TexturePresetDataPool> key, TexturePreset shared, TexturePreset male) {
        males(key, shared, WeightedPool.of(male));
    }

    default void bothSexes(RegistryKey<TexturePresetDataPool> key, TexturePreset shared, TexturePreset male, TexturePreset female) {
        define(key, TexturePresetDataPool.build(shared, Map.of(
                EntityCategories.MALE, WeightedPool.of(male),
                EntityCategories.FEMALE, WeightedPool.of(female))));
    }
}
