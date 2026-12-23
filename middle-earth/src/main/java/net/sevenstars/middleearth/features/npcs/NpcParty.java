package net.sevenstars.middleearth.features.npcs;

import net.minecraft.entity.LazyEntityReference;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import org.jspecify.annotations.Nullable;

import java.util.UUID;

public class NpcParty {
    private static final String LEADER_KEY = "PartyLeader";

    private @Nullable LazyEntityReference<NpcEntity> leader;

    // The leader's id, else own. Unresolved, so an unloaded or dead leader still names it
    public UUID key(NpcEntity self) {
        return leader == null ? self.getUuid() : leader.getUuid();
    }

    // A follower's follower joins the same party, so link a leader before its followers
    public void follow(NpcEntity newLeader) {
        LazyEntityReference<NpcEntity> above = newLeader.party().leader;
        leader = above != null ? above : LazyEntityReference.of(newLeader);
    }

    public void write(WriteView view) {
        LazyEntityReference.writeData(leader, view, LEADER_KEY);
    }

    public void read(ReadView view) {
        leader = LazyEntityReference.fromData(view, LEADER_KEY);
    }
}
