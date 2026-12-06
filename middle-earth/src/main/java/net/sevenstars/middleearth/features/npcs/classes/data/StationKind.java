package net.sevenstars.middleearth.features.npcs.classes.data;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringIdentifiable;

public enum StationKind implements StringIdentifiable {
    FORGE("forge"),
    OVEN("oven"),
    HEARTH("hearth"),
    LOOM("loom"),
    WOOD_PILE("wood_pile"),
    HIVE("hive"),
    LECTERN("lectern"),
    HAY("hay"),
    GRINDSTONE("grindstone"),
    TARGET("target"),
    // Worked where it lies, not at a bench
    FIELD("field");

    public static final Codec<StationKind> CODEC = StringIdentifiable.<StationKind>createCodec(StationKind::values);
    private final String name;

    StationKind(String name) {
        this.name = name;
    }

    @Override
    public String asString() {
        return name;
    }
}
