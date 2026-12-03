package net.sevenstars.middleearth.features.npcs.pathing;

import net.minecraft.block.BlockState;
import net.minecraft.block.DoorBlock;
import net.minecraft.block.FarmlandBlock;
import net.minecraft.block.FenceGateBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.entity.ai.pathing.LandPathNodeMaker;
import net.minecraft.entity.ai.pathing.PathContext;
import net.minecraft.entity.ai.pathing.PathNode;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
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
                if(isLadderCell(x, y, z) && reachesFloor(x, y, z))
                    count = addStep(successors, count, x, y, z);
            }
        }
        // Not through a face a block stands across, out of its cell or into it: a ladder's panel, an open trapdoor's leaf, a table
        int kept = 0;
        for(int i = 0; i < count; i++)
            if(!crossesFace(node, successors[i]) && clears(node, successors[i]) && cutsCorner(node, successors[i]))
                successors[kept++] = successors[i];
        count = kept;
        return count;
    }

    // Vanilla rounds a mob standing above half a block into the cell above it, which a low ceiling blocks; on a ladder the start is the ladder's own cell, not a floor beside it
    @Override
    public PathNode getStart() {
        BlockPos feet = entity.getBlockPos();
        if(isLadderCell(feet.getX(), feet.getY(), feet.getZ()))
            return getStart(feet);
        PathNode start = super.getStart();
        // Over open air vanilla starts under a corner of the body. Half on a bed in Gondor, the way from there led the head into a lantern and a wall's post; from under its middle it steps off the bed first
        if(start.penalty >= 0 && (start.x != feet.getX() || start.z != feet.getZ())) {
            PathNode middle = getStart(feet);
            if(middle.type != PathNodeType.OPEN && middle.penalty >= 0)
                return middle;
        }
        if(start.penalty >= 0)
            return start;
        start = getStart(feet);
        if(start.penalty >= 0)
            return start;
        // On a flower pot the walker is in the pot's cell, and the floor it stands on is the one of the cell above
        PathNode above = getStart(feet.up());
        if(above.penalty >= 0 && Math.abs(floorAt(feet.getX(), feet.getY() + 1, feet.getZ()) - entity.getY()) < 0.01)
            return above;
        // Pushed on to a sill into a window pane's cell, the search has a blocked cell to start from and finds nothing; the way out starts on a floor beside it, or one down
        for(Direction side : Direction.Type.HORIZONTAL) {
            BlockPos level = feet.offset(side);
            for(int down = 0; down <= 1; down++) {
                PathNode beside = getStart(level.down(down));
                if(beside.type == PathNodeType.WALKABLE && !crossesFace(start, getNode(level)))
                    return beside;
            }
        }
        return start;
    }

    // A ladder hung in the air is no way up or down: the column has to end on a floor
    private boolean reachesFloor(int x, int y, int z) {
        if(!isClimbable(x, y, z))
            y--;
        while(isClimbable(x, y, z))
            y--;
        return coversMiddle(stateAt(x, y, z).getCollisionShape(context.getWorld(), probe), 0);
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

    // Between floors at different heights the body is at the higher one over both cells, so the lower cell needs the headroom for that
    private boolean clears(PathNode from, PathNode to) {
        double fromFloor = floorY(context.getWorld(), probe.set(from.x, from.y, from.z), entity.getStepHeight());
        double toFloor = floorY(context.getWorld(), probe.set(to.x, to.y, to.z), entity.getStepHeight());
        PathNode low = fromFloor < toFloor ? from : to;
        return fromFloor == toFloor || from.x == to.x && from.z == to.z || headFits(context, low.x, low.y, low.z, entity, Math.max(fromFloor, toFloor));
    }

    // Where feet stand in a cell: the floor under it, and what lies in it up to a step. A bucket, in the middle of its cell and just over a step, is hopped on to; vanilla plans the cell as bare floor and the walker would push against it. A door's leaf is at the side
    public static double floorY(BlockView world, BlockPos cell, double step) {
        VoxelShape own = world.getBlockState(cell).getCollisionShape(world, cell);
        double top = own.isEmpty() ? 0 : own.getMax(Direction.Axis.Y);
        return getFeetY(world, cell) + (top <= step || top < 1 && coversMiddle(own, 0) ? top : 0);
    }

    // A diagonal step cuts across the two cells beside it, so the walk through one of them has to be open
    private boolean cutsCorner(PathNode from, PathNode to) {
        if(from.x == to.x || from.z == to.z)
            return true;
        PathNode east = getNode(to.x, from.y, from.z);
        PathNode south = getNode(from.x, from.y, to.z);
        return isLevel(from, to) && (!crossesFace(from, east) && !crossesFace(east, to) || !crossesFace(from, south) && !crossesFace(south, to));
    }

    // The body passes over both corners of a diagonal step, so it is taken on level ground only. Over a drop, which vanilla allows, it hangs in the air off a ladder or up a stair; over a stool it is lifted into a beam the two ends clear
    private boolean isLevel(PathNode from, PathNode to) {
        double floor = floorAt(from.x, from.y, from.z);
        return floorAt(to.x, to.y, to.z) == floor && floorAt(to.x, from.y, from.z) == floor && floorAt(from.x, from.y, to.z) == floor;
    }

    private double floorAt(int x, int y, int z) {
        return floorY(context.getWorld(), probe.set(x, y, z), entity.getStepHeight());
    }

    private boolean crossesFace(PathNode from, PathNode to) {
        int dx = Integer.signum(to.x - from.x);
        int dz = Integer.signum(to.z - from.z);
        for(Direction move : Direction.Type.HORIZONTAL) {
            if(move.getOffsetX() == dx && dx != 0 || move.getOffsetZ() == dz && dz != 0) {
                if(covers(from, move) || covers(to, move.getOpposite()))
                    return true;
            }
        }
        return false;
    }

    // Whether a block's own shape stands across that side of its cell anywhere up the walker's height, from a step up, leaving no room to walk past; a shut door or hatch is walked through to open it
    // Measured from the feet: on a bed the node is the cell above, and from its bottom a tall man met a hatch he clears
    private boolean covers(PathNode node, Direction face) {
        if(node.type == PathNodeType.WALKABLE_DOOR)
            return false;
        Direction.Axis across = face.rotateYClockwise().getAxis();
        double feet = floorAt(node.x, node.y, node.z) - node.y;
        for(int up = 0; up < feet + entity.getHeight(); up++) {
            BlockState state = stateAt(node.x, node.y + up, node.z);
            if(isHatch(state, stateAt(node.x, node.y + up - 1, node.z)) && !state.get(TrapdoorBlock.OPEN))
                continue;
            // A door's upper half turns after its lower one, and the path is planned again in between
            if(state.getBlock() instanceof DoorBlock && state.get(DoorBlock.HALF) == DoubleBlockHalf.UPPER)
                state = stateAt(node.x, node.y + up - 1, node.z);
            VoxelShape side = state.getCollisionShape(context.getWorld(), probe).getFace(face);
            if(side.getMin(Direction.Axis.Y) + up < feet + entity.getHeight() && side.getMax(Direction.Axis.Y) + up > feet + entity.getStepHeight() && side.getMax(across) - side.getMin(across) > 1 - entity.getWidth())
                return true;
        }
        return false;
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
        if(type != PathNodeType.FENCE && type != PathNodeType.BLOCKED)
            return type;
        BlockState state = context.getBlockState(probe.set(x, y, z));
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
        // Vanilla takes a trapdoor for a floor open or shut, and the top of a ladder's panel for one; an open leaf or a panel is at the side, and without a floor under the middle of the cell there is nothing to stand on
        if((type == PathNodeType.DANGER_TRAPDOOR || type == PathNodeType.WALKABLE) && !coversMiddle(context.getBlockState(probe.set(x, y, z)).getCollisionShape(context.getWorld(), probe), 0)
                && !topUnder(context.getBlockState(probe.set(x, y - 1, z)).getCollisionShape(context.getWorld(), probe), mob.getWidth()))
            return PathNodeType.OPEN;
        if(type == PathNodeType.WALKABLE && fillsMiddle(context, x, y, z, mob))
            return PathNodeType.BLOCKED;
        return type == PathNodeType.WALKABLE && !headFits(context, x, y, z, mob, floorY(context.getWorld(), probe.set(x, y, z), mob.getStepHeight())) ? PathNodeType.BLOCKED : type;
    }

    // Vanilla walks through any block that is not a whole cube unless the block says otherwise, and most furniture does not: a thin barrel or a table up to the cell's top; a composter's thin walls leave its middle free
    private boolean fillsMiddle(PathContext context, int x, int y, int z, MobEntity mob) {
        VoxelShape shape = context.getBlockState(probe.set(x, y, z)).getCollisionShape(context.getWorld(), probe);
        return shape.getBoundingBoxes().stream().anyMatch(box -> box.maxY >= 1 && boxCoversMiddle(box, mob.getWidth()));
    }

    // Whether the block's top is under the walker's body: a composter's rim is not, it is 2 pixels thick round a hollow
    private static boolean topUnder(VoxelShape shape, double width) {
        double top = shape.isEmpty() ? 0 : shape.getMax(Direction.Axis.Y);
        return coversMiddle(shape, 0) && shape.getBoundingBoxes().stream().anyMatch(box -> box.maxY >= top - 1.0E-6 && boxCoversMiddle(box, width));
    }

    private static boolean boxCoversMiddle(Box box, double width) {
        return box.minX < 0.5 + width / 2 && box.maxX > 0.5 - width / 2 && box.minZ < 0.5 + width / 2 && box.maxZ > 0.5 - width / 2;
    }

    // Vanilla looks at whole cells above the walker; its head reaches further standing on a crate, or on a gate's top 1.5 up from the cell below, up to what hangs in the third cell
    private boolean headFits(PathContext context, int x, int y, int z, MobEntity mob, double feet) {
        double head = feet - y + mob.getHeight();
        for(int up = 1; up < head; up++) {
            VoxelShape shape = context.getBlockState(probe.set(x, y + up, z)).getCollisionShape(context.getWorld(), probe);
            if(!shape.isEmpty() && up + shape.getMin(Direction.Axis.Y) < head && coversMiddle(shape, mob.getWidth()))
                return false;
        }
        return true;
    }

    // Whether a shape stands in the way of a walker down the middle of its cell
    private static boolean coversMiddle(VoxelShape shape, double width) {
        return shape.getMin(Direction.Axis.X) < 0.5 + width / 2 && shape.getMax(Direction.Axis.X) > 0.5 - width / 2
                && shape.getMin(Direction.Axis.Z) < 0.5 + width / 2 && shape.getMax(Direction.Axis.Z) > 0.5 - width / 2;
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
