package net.sevenstars.middleearth.features.npcs.settlement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.RegistryKey;
import net.sevenstars.middleearth.features.npcs.classes.NpcClass;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public record Place(Map<String, Nest<RegistryKey<NpcClass>>> nests) {
    public static final Codec<Place> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.unboundedMap(Codec.STRING, Nest.PEOPLE).fieldOf("nests").forGetter(Place::nests)
    ).apply(instance, Place::new));

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final Map<String, Nest<RegistryKey<NpcClass>>> nests = new LinkedHashMap<>();

        public Builder nest(String word, Nest.Builder<RegistryKey<NpcClass>> nest) {
            if(nests.put(word, nest.build()) != null)
                throw new IllegalStateException("Nest " + word + " is defined twice");
            return this;
        }

        Place build() {
            return new Place(Collections.unmodifiableMap(nests));
        }
    }
}
