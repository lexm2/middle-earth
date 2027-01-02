package net.sevenstars.middleearth.features.watchstone;

import com.mojang.serialization.Codec;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.Uuids;
import net.minecraft.world.PersistentState;
import net.minecraft.world.PersistentStateType;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.stream.Collectors;

// Everyone's bond, offline players too
class StoneBonds extends PersistentState {
    private static final Codec<StoneBonds> CODEC = Codec.unboundedMap(Uuids.STRING_CODEC, StoneBond.CODEC)
            .xmap(StoneBonds::new, StoneBonds::inUse).fieldOf("bonds").codec();
    private static final PersistentStateType<StoneBonds> TYPE = new PersistentStateType<>("middle_earth_watch_stones", StoneBonds::new, CODEC, (DataFixTypes) null);

    private final Map<UUID, StoneBond> bonds;

    private StoneBonds() {
        this(Map.of());
    }

    private StoneBonds(Map<UUID, StoneBond> bonds) {
        this.bonds = new HashMap<>(bonds);
    }

    static StoneBonds of(MinecraftServer server) {
        return server.getOverworld().getPersistentStateManager().getOrCreate(TYPE);
    }

    private Map<UUID, StoneBond> inUse() {
        return bonds.entrySet().stream().filter(entry -> !entry.getValue().isEmpty()).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    StoneBond get(UUID player) {
        return bonds.computeIfAbsent(player, id -> new StoneBond());
    }

    void change(UUID player, Consumer<StoneBond> change) {
        change.accept(get(player));
        markDirty();
    }
}
