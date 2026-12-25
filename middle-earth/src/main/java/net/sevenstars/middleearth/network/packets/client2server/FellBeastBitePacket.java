package net.sevenstars.middleearth.network.packets.client2server;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.sevenstars.api.network.contexts.ServerPacketContext;
import net.sevenstars.api.network.packets.ClientToServerPacket;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.entity.beasts.fell_beast.FellBeastEntity;

public class FellBeastBitePacket extends ClientToServerPacket<FellBeastBitePacket> {
    public static final Id<FellBeastBitePacket> ID = new Id<>(MiddleEarth.id("fell_beast_bite_packet"));
    public static final FellBeastBitePacket INSTANCE = new FellBeastBitePacket();
    public static final PacketCodec<RegistryByteBuf, FellBeastBitePacket> CODEC = PacketCodec.unit(INSTANCE);

    @Override
    public Id<FellBeastBitePacket> getId() {
        return ID;
    }

    @Override
    public PacketCodec<RegistryByteBuf, FellBeastBitePacket> streamCodec() {
        return CODEC;
    }

    @Override
    public void process(ServerPacketContext context) {
        context.player().getEntityWorld().getServer().execute(() -> {
            if (context.player().getVehicle() instanceof FellBeastEntity beast && beast.getControllingPassenger() == context.player()) beast.bite();
        });
    }
}
