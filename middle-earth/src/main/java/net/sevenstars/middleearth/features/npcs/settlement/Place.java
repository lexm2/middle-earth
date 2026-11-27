package net.sevenstars.middleearth.features.npcs.settlement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.RegistryKey;
import net.sevenstars.middleearth.features.npcs.classes.NpcClass;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public record Place(Map<String, Nest<RegistryKey<NpcClass>>> nests, Map<String, Nest<Nest.Animal>> animals) {
    public static final Codec<Place> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.unboundedMap(Codec.STRING, Nest.PEOPLE).fieldOf("nests").forGetter(Place::nests),
            Codec.unboundedMap(Codec.STRING, Nest.ANIMALS).optionalFieldOf("animals", Map.of()).forGetter(Place::animals)
    ).apply(instance, Place::new));

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final Map<String, Nest<RegistryKey<NpcClass>>> nests = new LinkedHashMap<>();
        private final Map<String, Nest<Nest.Animal>> animals = new LinkedHashMap<>();

        public Builder nest(String word, Nest.Builder<RegistryKey<NpcClass>> nest) {
            if(nests.put(word, nest.build()) != null)
                throw new IllegalStateException("Nest " + word + " is defined twice");
            return this;
        }

        public Builder animals(String word, Nest.Builder<Nest.Animal> nest) {
            if(animals.put(word, nest.build()) != null)
                throw new IllegalStateException("Animal nest " + word + " is defined twice");
            return this;
        }

        Place build() {
            return new Place(Collections.unmodifiableMap(nests), Collections.unmodifiableMap(animals));
        }
    }
}
