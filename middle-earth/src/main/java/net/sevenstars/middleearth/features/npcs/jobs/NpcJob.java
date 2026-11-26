package net.sevenstars.middleearth.features.npcs.jobs;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.util.StringIdentifiable;
import net.sevenstars.middleearth.features.npcs.classes.data.Gear;
import net.sevenstars.middleearth.features.npcs.classes.data.RoutineData;
import net.sevenstars.middleearth.features.npcs.settlement.MarkerKind;

import java.util.List;
import java.util.Optional;

// Comes from the nest or party, on top of the class. Without a routine the npc keeps its class's.
// The gear is only the slots the job overrides
public record NpcJob(Category category, Optional<RoutineData> routine, Gear gear, List<MarkerKind> stationMarkers) {
    public static final Codec<NpcJob> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Category.CODEC.fieldOf("category").forGetter(job -> job.category()),
            RoutineData.CODEC.optionalFieldOf("routine").forGetter(job -> job.routine()),
            Gear.CODEC.optionalFieldOf("gear", Gear.EMPTY).forGetter(job -> job.gear()),
            MarkerKind.CODEC.listOf().optionalFieldOf("station_markers", List.of()).forGetter(job -> job.stationMarkers())
    ).apply(instance, (category, routine, gear, stationMarkers) -> new NpcJob(category, routine, gear, stationMarkers)));

    // A trade's tool goes in the main hand, or nothing if it has none
    private static final Gear NO_TOOL = Gear.builder().none(EquipmentSlot.MAINHAND).build();

    public NpcJob {
        stationMarkers = List.copyOf(stationMarkers);
    }

    public static NpcJob trade() {
        return new NpcJob(Category.TRADE, Optional.empty(), NO_TOOL, List.of());
    }

    public static NpcJob trade(RoutineData routine) {
        return new NpcJob(Category.TRADE, Optional.of(routine), NO_TOOL, List.of());
    }

    public static NpcJob duty() {
        return new NpcJob(Category.DUTY, Optional.empty(), Gear.EMPTY, List.of());
    }

    public static NpcJob duty(RoutineData routine) {
        return new NpcJob(Category.DUTY, Optional.of(routine), Gear.EMPTY, List.of());
    }

    public NpcJob gear(Gear.Builder gear) {
        return new NpcJob(category, routine, gear.build(), stationMarkers);
    }

    public NpcJob atMarkers(MarkerKind... kinds) {
        return new NpcJob(category, routine, gear, List.of(kinds));
    }

    // A trade replaces the class name (Shire Baker), a duty keeps it (Gondor Knight)
    public enum Category implements StringIdentifiable {
        TRADE("trade"),
        DUTY("duty");

        public static final Codec<Category> CODEC = StringIdentifiable.<Category>createCodec(Category::values);
        private final String name;

        Category(String name) {
            this.name = name;
        }

        @Override
        public String asString() {
            return name;
        }
    }
}
