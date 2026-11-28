package net.sevenstars.middleearth.features.npcs.pathing;

import net.minecraft.block.BlockState;
import net.minecraft.block.FarmlandBlock;
import net.minecraft.block.FenceGateBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.block.WallMountedBlock;
import net.minecraft.block.enums.BlockFace;
import net.minecraft.entity.ai.pathing.LandPathNodeMaker;
import net.minecraft.entity.ai.pathing.PathContext;
import net.minecraft.entity.ai.pathing.PathNode;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.sevenstars.middleearth.block.special.LargeDoorBlock;
import net.sevenstars.middleearth.utils.BlockTagsME;

// Vanilla has no ladders, walks across fields as if they were road, and does not know a gate, a large door or a hatch can be opened
public class NpcPathNodeMaker extends LandPathNodeMaker {
    private static final float FIELD_PENALTY = 8f;
    // Same as a field, so an open way up to about that much longer wins
    private static final float OPENABLE_PENALTY = 8f;

    private final BlockPos.Mutable probe = new BlockPos.Mutable();

    @Override
    public int getSuccessors(PathNode[] successors, PathNode node) {
        int count = super.getSuccessors(successors, node);
        for(int i = 0; i < count; i++) {
            PathNode next = successors[i];
            if(isFarmland(stateAt(next.x, next.y - 1, next.z)))
                next.penalty = Math.max(next.penalty, FIELD_PENALTY);
            if(isShutGate(stateAt(next.x, next.y, next.z)))
                next.penalty = Math.max(next.penalty, OPENABLE_PENALTY);
        }
        if(isLadderCell(node.x, node.y, node.z)) {
            if(isLadderCell(node.x, node.y + 1, node.z) && hasTop(node.x, node.y + 1, node.z))
                count = addStep(successors, count, node.x, node.y + 1, node.z);
            if(isLadderCell(node.x, node.y - 1, node.z))
                count = addStep(successors, count, node.x, node.y - 1, node.z);
        }
        // Onto a ladder from the side, from a floor beside its top or through the hole above it, which vanilla takes for a fall
        for(Direction side : Direction.Type.HORIZONTAL) {
            for(int down = 0; down <= 1; down++) {
                int x = node.x + side.getOffsetX();
                int y = node.y - down;
                int z = node.z + side.getOffsetZ();
                // Not under a shut hatch beside the walker, which is stepped through so that it gets opened
                BlockState above = stateAt(x, node.y, z);
                if(down == 1 && isHatch(above, stateAt(x, y, z)) && !above.get(TrapdoorBlock.OPEN))
                    continue;
                // Not through the backing plate of a wall ladder, which is on the face opposite its facing
                BlockState rung = stateAt(x, y, z);
                boolean plate = rung.isIn(BlockTags.CLIMBABLE) && rung.contains(Properties.HORIZONTAL_FACING) && rung.get(Properties.HORIZONTAL_FACING) == side
                        && (!rung.contains(WallMountedBlock.FACE) || rung.get(WallMountedBlock.FACE) == BlockFace.WALL);
                if(!plate && isLadderCell(x, y, z))
                    count = addStep(successors, count, x, y, z);
            }
        }
        return count;
    }

    // Vanilla rounds a mob standing above half a block into the cell above it, which a low ceiling blocks
    @Override
    public PathNode getStart() {
        PathNode start = super.getStart();
        return start.penalty >= 0 ? start : getStart(entity.getBlockPos());
    }

    private int addStep(PathNode[] successors, int count, int x, int y, int z) {
        if(count >= successors.length)
            return count;
        PathNode node = getNode(x, y, z);
        if(node == null || node.visited)
            return count;
        for(int i = 0; i < count; i++) {
            if(successors[i] == node)
                return count;
        }
        node.type = PathNodeType.WALKABLE;
        BlockState state = stateAt(x, y, z);
        if(isHatch(state, stateAt(x, y - 1, z)) && !state.get(TrapdoorBlock.OPEN))
            node.penalty = Math.max(node.penalty, OPENABLE_PENALTY);
        successors[count] = node;
        return count + 1;
    }

    private BlockState stateAt(int x, int y, int z) {
        return context.getBlockState(probe.set(x, y, z));
    }

    private boolean isClimbable(int x, int y, int z) {
        return stateAt(x, y, z).isIn(BlockTags.CLIMBABLE);
    }

    private boolean isPassable(int x, int y, int z) {
        BlockState state = stateAt(x, y, z);
        return state.isIn(BlockTags.CLIMBABLE) || state.getCollisionShape(context.getWorld(), probe).isEmpty() || isHatch(state, stateAt(x, y - 1, z));
    }

    // A gate or a large door is walkable where there is a floor under it, not a gate or fence; most gates in Dale hang in the air
    @Override
    public PathNodeType getDefaultNodeType(PathContext context, int x, int y, int z) {
        PathNodeType type = super.getDefaultNodeType(context, x, y, z);
        BlockState state = context.getBlockState(probe.set(x, y, z));
        // Vanilla takes any block that is not a full cube for open, a table included; one taller than a step is in the way
        if((type == PathNodeType.OPEN || type == PathNodeType.WALKABLE) && !state.isIn(BlockTags.CLIMBABLE) && state.getCollisionShape(context.getWorld(), probe).getMax(Direction.Axis.Y) > entity.getStepHeight())
            return PathNodeType.BLOCKED;
        if(type != PathNodeType.FENCE && type != PathNodeType.BLOCKED)
            return type;
        if(!isShutGate(state) && !(state.getBlock() instanceof LargeDoorBlock && !state.get(LargeDoorBlock.OPEN)))
            return type;
        BlockState below = context.getBlockState(probe.set(x, y - 1, z));
        boolean floor = !below.getCollisionShape(context.getWorld(), probe).isEmpty()
                && !(below.getBlock() instanceof FenceGateBlock || below.isIn(BlockTags.FENCES) || below.isIn(BlockTags.WALLS));
        return floor ? PathNodeType.WALKABLE_DOOR : type;
    }

    // The upper cells of a large door are headroom for a walker in the door's bottom cell, not somewhere to stand
    @Override
    public PathNodeType getNodeType(PathContext context, int x, int y, int z, MobEntity mob) {
        PathNodeType type = super.getNodeType(context, x, y, z, mob);
        if(type == PathNodeType.WALKABLE_DOOR && context.getBlockState(probe.set(x, y, z)).getBlock() instanceof LargeDoorBlock
                && context.getBlockState(probe.set(x, y - 1, z)).getBlock() instanceof LargeDoorBlock)
            return PathNodeType.BLOCKED;
        return type;
    }

    private static boolean isShutGate(BlockState state) {
        return state.getBlock() instanceof FenceGateBlock && !state.get(FenceGateBlock.OPEN);
    }

    // A wooden trapdoor right above a ladder it lines up with is a climb, as the ladder goes on through it when it is open
    public static boolean isHatch(BlockState state, BlockState below) {
        return state.getBlock() instanceof TrapdoorBlock trapdoor && trapdoor.getBlockSetType().canOpenByHand()
                && below.isIn(BlockTags.CLIMBABLE) && below.contains(Properties.HORIZONTAL_FACING) && below.get(Properties.HORIZONTAL_FACING) == state.get(TrapdoorBlock.FACING);
    }

    // Above the top needs a floor to step off onto, unlike a one-block garden fence
    private boolean isLadderCell(int x, int y, int z) {
        if(!isPassable(x, y, z) || !isPassable(x, y + 1, z))
            return false;
        return isClimbable(x, y, z) || isClimbable(x, y - 1, z) && hasLanding(x, y, z);
    }

    // A ladder is only climbed to somewhere to stand at its top, or a walker left there climbs off the end of it
    private boolean hasTop(int x, int y, int z) {
        while(isClimbable(x, y, z))
            y++;
        return isLadderCell(x, y, z);
    }

    private boolean hasLanding(int x, int y, int z) {
        for(Direction side : Direction.Type.HORIZONTAL) {
            int nextX = x + side.getOffsetX();
            int nextZ = z + side.getOffsetZ();
            for(int up = 0; up <= 1; up++) {
                int floor = y + up - 1;
                if(isPassable(nextX, floor + 1, nextZ) && isPassable(nextX, floor + 2, nextZ) && !isPassable(nextX, floor, nextZ))
                    return true;
            }
        }
        return false;
    }

    private static boolean isFarmland(BlockState state) {
        return state.getBlock() instanceof FarmlandBlock || state.isIn(BlockTagsME.FARMLANDS);
    }
}
