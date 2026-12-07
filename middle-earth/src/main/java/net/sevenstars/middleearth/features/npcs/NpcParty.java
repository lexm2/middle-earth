package net.sevenstars.middleearth.features.npcs;

import net.minecraft.entity.LazyEntityReference;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

import java.util.UUID;

public class NpcParty {
    private static final String LEADER_KEY = "PartyLeader";
    private static final String ESCORT_KEY = "PartyEscort";
    private static final String ESCORTING_KEY = "Escorting";

    private @Nullable LazyEntityReference<NpcEntity> leader;
    private @Nullable LazyEntityReference<NpcEntity> escort;
    // Saved, or a reloaded escort would follow its ward forever
    private boolean escorting;

    public @Nullable NpcEntity leader(World world) {
        return living(leader, world);
    }

    public @Nullable NpcEntity escort(World world) {
        return living(escort, world);
    }

    public boolean isEscorting() {
        return escorting;
    }

    // What a party is known by: a member's is its leader's id, anyone else's is its own. The reference is not resolved,
    // so a leader in another chunk or dead still names the party
    public UUID key(NpcEntity self) {
        return leader == null ? self.getUuid() : leader.getUuid();
    }

    public void follow(NpcEntity newLeader) {
        leader = LazyEntityReference.of(newLeader);
    }

    public void startEscort(NpcEntity self, NpcEntity ward) {
        leader = LazyEntityReference.of(ward);
        escorting = true;
        ward.party().escortedBy(self);
    }

    public void escortedBy(NpcEntity newEscort) {
        escort = LazyEntityReference.of(newEscort);
    }

    public void write(WriteView view) {
        LazyEntityReference.writeData(leader, view, LEADER_KEY);
        LazyEntityReference.writeData(escort, view, ESCORT_KEY);
        view.putBoolean(ESCORTING_KEY, escorting);
    }

    public void read(ReadView view) {
        leader = LazyEntityReference.fromData(view, LEADER_KEY);
        escort = LazyEntityReference.fromData(view, ESCORT_KEY);
        escorting = view.getBoolean(ESCORTING_KEY, false);
    }

    private static @Nullable NpcEntity living(@Nullable LazyEntityReference<NpcEntity> reference, World world) {
        NpcEntity npc = LazyEntityReference.resolve(reference, world, NpcEntity.class);
        return npc != null && npc.isAlive() ? npc : null;
    }
}
