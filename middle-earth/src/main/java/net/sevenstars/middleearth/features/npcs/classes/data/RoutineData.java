package net.sevenstars.middleearth.features.npcs.classes.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.StringIdentifiable;

// When an npc is out
public record RoutineData(Period period, boolean timid, boolean confined) {
    public static final Codec<RoutineData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Period.CODEC.fieldOf("period").forGetter(routineData -> routineData.period()),
            Codec.BOOL.optionalFieldOf("timid", false).forGetter(routineData -> routineData.timid()),
            Codec.BOOL.optionalFieldOf("confined", false).forGetter(routineData -> routineData.confined())
    ).apply(instance, (period, timid, confined) -> new RoutineData(period, timid, confined)));

    public static Builder builder(Period period) {
        return new Builder(period);
    }

    public enum Period implements StringIdentifiable {
        DAY("day"),
        SHIFTS("shifts"),
        ALWAYS("always");

        public static final Codec<Period> CODEC = StringIdentifiable.<Period>createCodec(Period::values);
        private final String name;

        Period(String name) {
            this.name = name;
        }

        @Override
        public String asString() {
            return name;
        }
    }

    public static class Builder {
        private final Period period;
        private boolean timid;
        private boolean confined;

        private Builder(Period period) {
            this.period = period;
        }

        // Runs home from a fight and leaves it to the guards
        public Builder timid() {
            timid = true;
            return this;
        }

        // Keeps to its bed, at any hour
        public Builder confined() {
            confined = true;
            return this;
        }

        public RoutineData build() {
            return new RoutineData(period, timid, confined);
        }
    }
}
