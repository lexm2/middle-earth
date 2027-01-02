package net.sevenstars.middleearth.features.sounding;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import net.sevenstars.middleearth.sound.SoundsME;

import java.util.Optional;

// The layer is how deep it was found, 0 for the tapped block
public record Echo(SoundEvent sound, BlockPos source, int layer) {
    public static final PacketCodec<RegistryByteBuf, Echo> PACKET_CODEC = PacketCodec.tuple(
            PacketCodecs.registryValue(RegistryKeys.SOUND_EVENT), Echo::sound,
            BlockPos.PACKET_CODEC, Echo::source,
            PacketCodecs.VAR_INT, Echo::layer,
            Echo::new);

    // Above 1 it is no louder, only heard from further away: 16 blocks times this
    public static final float VOLUME = 2;

    // The shallowest ore behind the wall, or the open space that stops the sound first
    public static Optional<Echo> find(World world, BlockPos wall, Direction side, int depth, int radius, Hearing hearing) {
        Direction across = side.getAxis().isHorizontal() ? Direction.UP : Direction.NORTH;
        Direction along = side.getAxis() == Direction.Axis.X ? Direction.NORTH : Direction.EAST;

        for (int layer = 0; layer < depth; layer++) {
            BlockPos center = wall.offset(side.getOpposite(), layer);
            // The void under bedrock is not a cave
            if (center.getY() < world.getBottomY())
                return Optional.empty();

            for (BlockPos pos : BlockPos.iterateInSquare(center, radius, across, along)) {
                SoundEvent sound = OreEcho.getSound(world.getBlockState(pos), hearing);
                if (sound != null)
                    return Optional.of(new Echo(sound, pos.toImmutable(), layer));
            }
            if (!world.getBlockState(center).isOpaqueFullCube())
                return Optional.of(new Echo(SoundsME.SOUNDING_HOLLOW, center, layer));
        }
        return Optional.empty();
    }

    public boolean isHollow() {
        return sound == SoundsME.SOUNDING_HOLLOW;
    }
}
