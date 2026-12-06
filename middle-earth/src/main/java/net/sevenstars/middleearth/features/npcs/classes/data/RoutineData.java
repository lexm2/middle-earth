package net.sevenstars.middleearth.features.npcs.classes.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.collection.WeightedPool;

import java.util.ArrayList;
import java.util.List;

// When an npc is out and what it goes out to do, picked by weight
public record RoutineData(Period period, WeightedPool<Outing> outings, boolean timid, boolean keepsBounds, boolean confined, List<StationKind> stations) {
    public static final Codec<RoutineData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Period.CODEC.fieldOf("period").forGetter(routineData -> routineData.period()),
            WeightedPool.createCodec(Outing.CODEC).optionalFieldOf("outings", WeightedPool.empty()).forGetter(routineData -> routineData.outings()),
            Codec.BOOL.optionalFieldOf("timid", false).forGetter(routineData -> routineData.timid()),
            Codec.BOOL.optionalFieldOf("bounds", false).forGetter(routineData -> routineData.keepsBounds()),
            Codec.BOOL.optionalFieldOf("confined", false).forGetter(routineData -> routineData.confined()),
            StationKind.CODEC.listOf().optionalFieldOf("stations", List.of()).forGetter(routineData -> routineData.stations())
    ).apply(instance, (period, outings, timid, keepsBounds, confined, stations) -> new RoutineData(period, outings, timid, keepsBounds, confined, stations)));

    public RoutineData {
        stations = List.copyOf(stations);
    }

    public static Builder builder(Period period) {
        return new Builder(period);
    }

    public enum Outing implements StringIdentifiable {
        FISH("fish"),
        HUNT("hunt"),
        FORAGE("forage"),
        PATROL("patrol"),
        VISIT("visit"),
        TABLE("table"),
        WORK("work"),
        FARM("farm"),
        POST("post"),
        ESCORT("escort"),
        CHOP("chop"),
        MINE("mine");

        public static final Codec<Outing> CODEC = StringIdentifiable.<Outing>createCodec(Outing::values);
        private final String name;

        Outing(String name) {
            this.name = name;
        }

        @Override
        public String asString() {
            return name;
        }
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
        private final WeightedPool.Builder<Outing> outings = WeightedPool.builder();
        private final List<StationKind> stations = new ArrayList<>();
        private boolean timid;
        private boolean keepsBounds;
        private boolean confined;

        private Builder(Period period) {
            this.period = period;
        }

        public Builder add(Outing outing, int weight) {
            outings.add(outing, weight);
            return this;
        }

        // Runs home from a fight and leaves it to the guards
        public Builder timid() {
            timid = true;
            return this;
        }

        // Moves on for good within its birth land and never seeks a settlement
        public Builder keepingBounds() {
            keepsBounds = true;
            return this;
        }

        // Keeps to its bed, at any hour
        public Builder confined() {
            confined = true;
            return this;
        }

        public Builder working(StationKind... kinds) {
            stations.addAll(List.of(kinds));
            return this;
        }

        public RoutineData build() {
            return new RoutineData(period, outings.build(), timid, keepsBounds, confined, stations);
        }
    }
}
