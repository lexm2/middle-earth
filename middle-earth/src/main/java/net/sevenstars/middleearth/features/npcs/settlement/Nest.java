package net.sevenstars.middleearth.features.npcs.settlement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.EntityType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryFixedCodec;
import net.minecraft.util.collection.WeightedPool;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.sevenstars.middleearth.features.npcs.classes.NpcClass;
import net.sevenstars.middleearth.registries.DynamicRegistriesME;

public record Nest<T>(int respawnDelay, WeightedPool<T> entries) {
    // Three days, in ticks
    public static final int RESPAWN_TICKS = 24000 * 3;

    // Written as a key, read through the registry so an unknown class fails the load
    public static final Codec<Nest<RegistryKey<NpcClass>>> PEOPLE = codec(Codec.of(RegistryKey.createCodec(DynamicRegistriesME.NPC_CLASS),
            RegistryFixedCodec.of(DynamicRegistriesME.NPC_CLASS).map(npcClass -> npcClass.getKey().orElseThrow())));
    public static final Codec<Nest<Animal>> ANIMALS = codec(Animal.CODEC);

    private static <T> Codec<Nest<T>> codec(Codec<T> entry) {
        return RecordCodecBuilder.create(instance -> instance.group(
                Codec.INT.fieldOf("respawn_tick_delay").forGetter(Nest::respawnDelay),
                WeightedPool.createNonEmptyCodec(entry).fieldOf("entries").forGetter(Nest::entries)
        ).apply(instance, Nest::new));
    }

    public record Animal(EntityType<?> type, IntProvider count) {
        static final Codec<Animal> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                EntityType.CODEC.fieldOf("entity_type").forGetter(Animal::type),
                IntProvider.POSITIVE_CODEC.fieldOf("count").forGetter(Animal::count)
        ).apply(instance, Animal::new));

        public Animal(EntityType<?> type) {
            this(type, ConstantIntProvider.create(1));
        }

        public Animal(EntityType<?> type, int min, int max) {
            this(type, UniformIntProvider.create(min, max));
        }
    }

    public static Builder<RegistryKey<NpcClass>> people() {
        return new Builder<>();
    }

    public static Builder<Animal> animals() {
        return new Builder<>();
    }

    public static class Builder<T> {
        private final WeightedPool.Builder<T> entries = WeightedPool.builder();

        public Builder<T> add(T entry, int weight) {
            entries.add(entry, weight);
            return this;
        }

        Nest<T> build() {
            return new Nest<>(RESPAWN_TICKS, entries.build());
        }
    }
}
