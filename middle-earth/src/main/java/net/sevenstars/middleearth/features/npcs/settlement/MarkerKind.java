package net.sevenstars.middleearth.features.npcs.settlement;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringIdentifiable;

public enum MarkerKind implements StringIdentifiable {
    GUARD_POST("guard_post"),
    ENTRANCE("entrance"),
    SPAWN_NPC("spawn_npc"),
    // What it faces is off limits to npcs: doors stay shut, seats and stores aren't features
    OFF_LIMITS("off_limits");

    public static final Codec<MarkerKind> CODEC = StringIdentifiable.<MarkerKind>createCodec(MarkerKind::values);
    private final String name;

    MarkerKind(String name) {
        this.name = name;
    }

    @Override
    public String asString() {
        return name;
    }
}
