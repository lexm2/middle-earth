package net.sevenstars.middleearth.features.npcs;

import net.minecraft.entity.LazyEntityReference;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

import java.util.UUID;

public class NpcParty {
    private static final String LEADER_KEY = "PartyLeader";

    private @Nullable LazyEntityReference<NpcEntity> leader;

    public @Nullable NpcEntity leader(World world) {
        return living(leader, world);
    }

    // What a party is known by: a member's is its leader's id, anyone else's is its own. The reference is not resolved,
    // so a leader in another chunk or dead still names the party
    public UUID key(NpcEntity self) {
        return leader == null ? self.getUuid() : leader.getUuid();
    }

    public void follow(NpcEntity newLeader) {
        leader = LazyEntityReference.of(newLeader);
    }

    public void write(WriteView view) {
        LazyEntityReference.writeData(leader, view, LEADER_KEY);
    }

    public void read(ReadView view) {
        leader = LazyEntityReference.fromData(view, LEADER_KEY);
    }

    private static @Nullable NpcEntity living(@Nullable LazyEntityReference<NpcEntity> reference, World world) {
        NpcEntity npc = LazyEntityReference.resolve(reference, world, NpcEntity.class);
        return npc != null && npc.isAlive() ? npc : null;
    }
}
