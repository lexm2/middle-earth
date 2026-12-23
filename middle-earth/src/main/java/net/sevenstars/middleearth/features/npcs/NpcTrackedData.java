package net.sevenstars.middleearth.features.npcs;

import net.minecraft.entity.data.TrackedDataHandler;
import net.minecraft.network.codec.PacketCodecs;
import net.sevenstars.middleearth.entity.TrackedDataHandlerRegistryME;

import java.util.Optional;

public class NpcTrackedData {
    public static final TrackedDataHandler<Optional<NpcIdentity>> NPC_IDENTITY = TrackedDataHandlerRegistryME.of("npc_identity", TrackedDataHandler.create(PacketCodecs.optional(NpcIdentity.PACKET_CODEC)));
    public static final TrackedDataHandler<Optional<NpcTextureData>> NPC_TEXTURE_DATA = TrackedDataHandlerRegistryME.of("npc_texture_data", TrackedDataHandler.create(PacketCodecs.optional(NpcTextureData.PACKET_CODEC)));
}
