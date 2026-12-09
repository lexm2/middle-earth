package net.sevenstars.middleearth.features.npcs.settlement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.collection.WeightedPool;
import net.sevenstars.middleearth.features.npcs.classes.NpcClass;

public record Nest<T>(int respawnDelay, WeightedPool<T> entries) {
    // Three days, in ticks
    public static final int RESPAWN_TICKS = 24000 * 3;

    public static final Codec<Nest<RegistryKey<NpcClass>>> PEOPLE = codec(NpcClass.KEY_CODEC);

    private static <T> Codec<Nest<T>> codec(Codec<T> entry) {
        return RecordCodecBuilder.create(instance -> instance.group(
                Codec.INT.fieldOf("respawn_tick_delay").forGetter(Nest::respawnDelay),
                WeightedPool.createNonEmptyCodec(entry).fieldOf("entries").forGetter(Nest::entries)
        ).apply(instance, Nest::new));
    }

    public static Builder<RegistryKey<NpcClass>> people() {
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
