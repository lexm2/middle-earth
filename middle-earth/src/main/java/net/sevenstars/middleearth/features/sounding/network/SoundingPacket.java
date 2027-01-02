package net.sevenstars.middleearth.features.sounding.network;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.features.sounding.Echo;
import net.sevenstars.middleearth.features.sounding.client.SoundingWave;

import java.util.Optional;

public record SoundingPacket(Vec3d hit, Direction side, Optional<Echo> echo) implements CustomPayload {
    public static final Id<SoundingPacket> ID = new Id<>(MiddleEarth.id("sounding"));
    public static final PacketCodec<RegistryByteBuf, SoundingPacket> CODEC = PacketCodec.tuple(
            Vec3d.PACKET_CODEC, SoundingPacket::hit,
            Direction.PACKET_CODEC, SoundingPacket::side,
            PacketCodecs.optional(Echo.PACKET_CODEC), SoundingPacket::echo,
            SoundingPacket::new);

    @Override
    public Id<SoundingPacket> getId() {
        return ID;
    }

    @Environment(EnvType.CLIENT)
    public void process(ClientPlayNetworking.Context context) {
        context.client().particleManager.addParticle(new SoundingWave(context.client().world, hit, side, echo.orElse(null)));
    }
}
