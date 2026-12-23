package net.sevenstars.middleearth.features.npcs.classes.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.StringIdentifiable;

import java.util.Locale;

// When an npc is out
public record RoutineData(Period period, boolean timid, boolean confined) {
    public static final Codec<RoutineData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Period.CODEC.fieldOf("period").forGetter(RoutineData::period),
            Codec.BOOL.optionalFieldOf("timid", false).forGetter(RoutineData::timid),
            Codec.BOOL.optionalFieldOf("confined", false).forGetter(RoutineData::confined)
    ).apply(instance, RoutineData::new));

    public enum Period implements StringIdentifiable {
        DAY,
        SHIFTS,
        ALWAYS;

        public static final Codec<Period> CODEC = StringIdentifiable.<Period>createCodec(Period::values);

        @Override
        public String asString() {
            return name().toLowerCase(Locale.ROOT);
        }
    }
}
