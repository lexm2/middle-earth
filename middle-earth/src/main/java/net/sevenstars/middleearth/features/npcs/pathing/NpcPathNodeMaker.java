package net.sevenstars.middleearth.features.npcs.pathing;

import net.minecraft.block.BlockState;
import net.minecraft.block.FarmlandBlock;
import net.minecraft.entity.ai.pathing.LandPathNodeMaker;
import net.minecraft.entity.ai.pathing.PathNode;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.sevenstars.middleearth.utils.BlockTagsME;

// Vanilla has no ladders, and walks across fields as if they were road
public class NpcPathNodeMaker extends LandPathNodeMaker {
    private static final float FIELD_PENALTY = 8f;

    private final BlockPos.Mutable probe = new BlockPos.Mutable();

    @Override
    public int getSuccessors(PathNode[] successors, PathNode node) {
        int count = super.getSuccessors(successors, node);
        for(int i = 0; i < count; i++) {
            PathNode next = successors[i];
            if(isFarmland(stateAt(next.x, next.y - 1, next.z)))
                next.penalty = Math.max(next.penalty, FIELD_PENALTY);
        }
        if(isLadderCell(node.x, node.y, node.z) && isLadderCell(node.x, node.y + 1, node.z))
            count = addClimb(successors, count, node.x, node.y + 1, node.z);
        return count;
    }

    private int addClimb(PathNode[] successors, int count, int x, int y, int z) {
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
        return state.isIn(BlockTags.CLIMBABLE) || state.getCollisionShape(context.getWorld(), probe).isEmpty();
    }

    // Above the top needs a floor to step off onto, unlike a one-block garden fence
    private boolean isLadderCell(int x, int y, int z) {
        if(!isPassable(x, y, z) || !isPassable(x, y + 1, z))
            return false;
        return isClimbable(x, y, z) || isClimbable(x, y - 1, z) && hasLanding(x, y, z);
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
