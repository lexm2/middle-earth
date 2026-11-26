package net.sevenstars.middleearth.features.npcs.classes.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.loot.LootTable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.StringIdentifiable;
import net.sevenstars.middleearth.MiddleEarth;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// When an npc is out and what it goes out to do, picked by weight
public record RoutineData(Period period, List<Entry> activities, Optional<RegistryKey<LootTable>> forage, boolean timid, boolean shunsSun, boolean keepsBounds, List<StationKind> stations) {
    public static final Codec<RoutineData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Period.CODEC.fieldOf("period").forGetter(routineData -> routineData.period()),
            Entry.CODEC.listOf().optionalFieldOf("activities", List.of()).forGetter(routineData -> routineData.activities()),
            RegistryKey.createCodec(RegistryKeys.LOOT_TABLE).optionalFieldOf("forage").forGetter(routineData -> routineData.forage()),
            Codec.BOOL.optionalFieldOf("timid", false).forGetter(routineData -> routineData.timid()),
            Codec.BOOL.optionalFieldOf("shuns_sun", false).forGetter(routineData -> routineData.shunsSun()),
            Codec.BOOL.optionalFieldOf("bounds", false).forGetter(routineData -> routineData.keepsBounds()),
            StationKind.CODEC.listOf().optionalFieldOf("stations", List.of()).forGetter(routineData -> routineData.stations())
    ).apply(instance, (period, activities, forage, timid, shunsSun, keepsBounds, stations) -> new RoutineData(period, activities, forage, timid, shunsSun, keepsBounds, stations)));

    // Picks by the biome foraged in. Used unless a routine names its own table
    public static final RegistryKey<LootTable> FORAGE = RegistryKey.of(RegistryKeys.LOOT_TABLE, MiddleEarth.id("forage"));

    // Nothing to go out for and never rests
    public static final RoutineData NONE = builder(Period.ALWAYS).build();

    public RoutineData {
        activities = List.copyOf(activities);
        stations = List.copyOf(stations);
    }

    public static Builder builder(Period period) {
        return new Builder(period);
    }

    // Goes outdoors only after dark. Under a roof it keeps its hours
    public RoutineData shunningSun() {
        return new RoutineData(period, activities, forage, timid, true, keepsBounds, stations);
    }

    public enum Activity implements StringIdentifiable {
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

        public static final Codec<Activity> CODEC = StringIdentifiable.<Activity>createCodec(Activity::values);
        private final String name;

        Activity(String name) {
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

    public record Entry(Activity activity, int weight) {
        public static final Codec<Entry> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Activity.CODEC.fieldOf("activity").forGetter(entry -> entry.activity()),
                Codec.INT.fieldOf("weight").forGetter(entry -> entry.weight())
        ).apply(instance, (activity, weight) -> new Entry(activity, weight)));
    }

    public static class Builder {
        private final Period period;
        private final List<Entry> activities = new ArrayList<>();
        private Optional<RegistryKey<LootTable>> forage = Optional.empty();
        private final List<StationKind> stations = new ArrayList<>();
        private boolean timid;
        private boolean keepsBounds;

        private Builder(Period period) {
            this.period = period;
        }

        public Builder add(Activity activity, int weight) {
            activities.add(new Entry(activity, weight));
            return this;
        }

        // Omitted: FORAGE
        public Builder foraging(RegistryKey<LootTable> table) {
            forage = Optional.of(table);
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

        public Builder working(StationKind... kinds) {
            stations.addAll(List.of(kinds));
            return this;
        }

        public RoutineData build() {
            return new RoutineData(period, activities, forage, timid, false, keepsBounds, stations);
        }
    }
}
