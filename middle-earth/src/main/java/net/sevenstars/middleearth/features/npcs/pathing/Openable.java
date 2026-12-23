package net.sevenstars.middleearth.features.npcs.pathing;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.DoorBlock;
import net.minecraft.block.FenceGateBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.entity.Entity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.sound.SoundCategory;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import net.sevenstars.middleearth.block.special.LargeDoorBlock;
import org.jetbrains.annotations.Nullable;

// What an NPC may open, all open or shut by Properties.OPEN
public enum Openable {
    DOOR, LARGE_DOOR, GATE, HATCH;

    // Null for anything else, iron doors included. Hatches need the block below
    @Nullable
    public static Openable of(BlockState state) {
        Block block = state.getBlock();
        if(block instanceof DoorBlock)
            return DoorBlock.canOpenByHand(state) ? DOOR : null;
        if(block instanceof LargeDoorBlock)
            return LARGE_DOOR;
        return block instanceof FenceGateBlock ? GATE : null;
    }

    // A hatch is a wooden trapdoor on a ladder it lines up with
    @Nullable
    public static Openable of(BlockState state, BlockState below) {
        Openable kind = of(state);
        if(kind != null)
            return kind;
        boolean hatch = state.getBlock() instanceof TrapdoorBlock trapdoor && trapdoor.getBlockSetType().canOpenByHand()
                && below.isIn(BlockTags.CLIMBABLE) && below.contains(Properties.HORIZONTAL_FACING) && below.get(Properties.HORIZONTAL_FACING) == state.get(TrapdoorBlock.FACING);
        return hatch ? HATCH : null;
    }

    @Nullable
    public static Openable of(BlockView world, BlockPos pos) {
        return of(world.getBlockState(pos), world.getBlockState(pos.down()));
    }

    // Only for the state of an openable
    public static boolean isOpen(BlockState state) {
        return state.get(Properties.OPEN);
    }

    // A large door opens at its origin
    public BlockPos anchor(BlockPos pos, BlockState state) {
        return this == LARGE_DOOR ? ((LargeDoorBlock) state.getBlock()).getOrigin(pos, state) : pos;
    }

    // Includes a door's upper half
    public Box shutBox(BlockPos anchor, BlockState state) {
        return switch(this) {
            case LARGE_DOOR -> ((LargeDoorBlock) state.getBlock()).getShutBox(anchor, state);
            case DOOR -> new Box(anchor).stretch(0, 1, 0);
            default -> new Box(anchor);
        };
    }

    // False when a large door has no room. A hatch is flipped, so its state must differ
    public boolean setOpen(Entity opener, World world, BlockState state, BlockPos pos, boolean open) {
        Block block = state.getBlock();
        switch(this) {
            case LARGE_DOOR -> {
                return ((LargeDoorBlock) block).setOpen(opener, world, state, pos, open);
            }
            case DOOR -> ((DoorBlock) block).setOpen(opener, world, state, pos, open);
            case HATCH -> ((TrapdoorBlock) block).flip(state, world, pos, null);
            case GATE -> {
                // Swings away from the opener
                Direction facing = opener.getHorizontalFacing();
                BlockState set = state.with(Properties.OPEN, open);
                if(open && state.get(FenceGateBlock.FACING) == facing.getOpposite())
                    set = set.with(FenceGateBlock.FACING, facing);
                world.setBlockState(pos, set, Block.NOTIFY_LISTENERS | Block.REDRAW_ON_MAIN_THREAD);
                FenceGateBlock gate = (FenceGateBlock) block;
                world.playSound(opener, pos, open ? gate.type.fenceGateOpen() : gate.type.fenceGateClose(), SoundCategory.BLOCKS, 1.0f, world.getRandom().nextFloat() * 0.1f + 0.9f);
                world.emitGameEvent(opener, open ? GameEvent.BLOCK_OPEN : GameEvent.BLOCK_CLOSE, pos);
            }
        }
        return true;
    }
}
