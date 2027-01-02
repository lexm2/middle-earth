package net.sevenstars.middleearth.features.sounding;

import net.minecraft.fluid.FluidState;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import net.sevenstars.middleearth.sound.SoundsME;

import java.util.Optional;

// The layer is how deep it was found, 0 for the tapped block
public record Echo(SoundEvent sound, BlockPos source, int layer, boolean ore) {
    public static final PacketCodec<RegistryByteBuf, Echo> PACKET_CODEC = PacketCodec.tuple(
            PacketCodecs.registryValue(RegistryKeys.SOUND_EVENT), Echo::sound,
            BlockPos.PACKET_CODEC, Echo::source,
            PacketCodecs.VAR_INT, Echo::layer,
            PacketCodecs.BOOLEAN, Echo::ore,
            Echo::new);

    // Above 1 it is no louder, only heard from further away: 16 blocks times this
    public static final float VOLUME = 2;

    // The nearest ore behind the wall, or the rarest for a hammer that knows each ore. Without one, the open space that stops the sound
    public static Optional<Echo> find(World world, BlockPos wall, Direction side, int depth, int radius, Hearing hearing) {
        // So the sounds can be learned on ore in plain sight
        OreEcho tapped = OreEcho.of(world.getBlockState(wall));
        if (tapped != null)
            return Optional.of(new Echo(tapped.heardWith(hearing), wall, 0, true));

        Direction across = side.getAxis().isHorizontal() ? Direction.UP : Direction.NORTH;
        Direction along = side.getAxis() == Direction.Axis.X ? Direction.NORTH : Direction.EAST;
        OreEcho rarest = null;
        Echo echo = null;

        for (int layer = 0; layer < depth; layer++) {
            BlockPos center = wall.offset(side.getOpposite(), layer);
            // The void under bedrock is not a cave
            if (center.getY() < world.getBottomY())
                break;

            for (BlockPos pos : BlockPos.iterateInSquare(center, radius, across, along)) {
                OreEcho ore = OreEcho.of(world.getBlockState(pos));
                if (ore == null || (rarest != null && ore.compareTo(rarest) >= 0))
                    continue;
                rarest = ore;
                echo = new Echo(ore.heardWith(hearing), pos.toImmutable(), layer, true);
                if (hearing != Hearing.EACH_ORE)
                    return Optional.of(echo);
            }
            // Checked after the ore, so ore beside the opening still counts
            if (!world.getBlockState(center).isOpaqueFullCube()) {
                if (echo == null)
                    echo = new Echo(getOpenSound(world.getFluidState(center)), center, layer, false);
                break;
            }
        }
        return Optional.ofNullable(echo);
    }

    private static SoundEvent getOpenSound(FluidState fluid) {
        if (fluid.isIn(FluidTags.LAVA))
            return SoundsME.SOUNDING_LAVA;
        return fluid.isIn(FluidTags.WATER) ? SoundsME.SOUNDING_WATER : SoundsME.SOUNDING_HOLLOW;
    }
}
