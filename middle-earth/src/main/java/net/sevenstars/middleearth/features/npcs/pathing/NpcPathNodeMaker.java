package net.sevenstars.middleearth.features.npcs.pathing;

import net.minecraft.block.BlockState;
import net.minecraft.block.DoorBlock;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.entity.ai.pathing.LandPathNodeMaker;
import net.minecraft.entity.ai.pathing.PathContext;
import net.minecraft.entity.ai.pathing.PathNode;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.sevenstars.middleearth.utils.BlockTagsME;

// Adds ladders, field penalties, and gates, large doors and hatches as openable
public class NpcPathNodeMaker extends LandPathNodeMaker {
    private static final float FIELD_PENALTY = 8f;
    // Same as a field, so a slightly longer open way wins
    private static final float OPENABLE_PENALTY = 8f;

    // Margin for being at a shape's top
    private static final double EDGE = 1.0E-3;

    private final BlockPos.Mutable probe = new BlockPos.Mutable();
    // Node being expanded
    private PathNode current;

    @Override
    public int getSuccessors(PathNode[] successors, PathNode node) {
        current = node;
        int count = super.getSuccessors(successors, node);
        for(int i = 0; i < count; i++) {
            PathNode next = successors[i];
            if(stateAt(next.x, next.y - 1, next.z).isIn(BlockTagsME.FARMLANDS))
                next.penalty = Math.max(next.penalty, FIELD_PENALTY);
            BlockState at = stateAt(next.x, next.y, next.z);
            if(Openable.of(at) == Openable.GATE && !Openable.isOpen(at))
                next.penalty = Math.max(next.penalty, OPENABLE_PENALTY);
        }
        if(isLadderCell(node.x, node.y, node.z)) {
            if(isLadderCell(node.x, node.y + 1, node.z) && hasTop(node.x, node.y + 1, node.z))
                count = addStep(node, successors, count, node.x, node.y + 1, node.z);
            if(isLadderCell(node.x, node.y - 1, node.z))
                count = addStep(node, successors, count, node.x, node.y - 1, node.z);
        }
        // Onto a ladder from a floor beside its top or through the hole above, which vanilla sees as a fall
        for(Direction side : Direction.Type.HORIZONTAL) {
            for(int down = 0; down <= 1; down++) {
                int x = node.x + side.getOffsetX();
                int y = node.y - down;
                int z = node.z + side.getOffsetZ();
                // A shut hatch beside is stepped through so it gets opened
                if(down == 1 && isShutHatch(x, node.y, z))
                    continue;
                if(isLadderCell(x, y, z) && reachesFloor(x, y, z))
                    count = addStep(node, successors, count, x, y, z);
            }
        }
        return count;
    }

    @Override
    protected boolean isValidAdjacentSuccessor(PathNode candidate, PathNode from) {
        return super.isValidAdjacentSuccessor(candidate, from) && canPassBetween(from, candidate);
    }

    // Vanilla does not pass the from node here
    @Override
    protected boolean isValidDiagonalSuccessor(PathNode diagonal) {
        // The corner test needs level floors, so clears is not needed
        return super.isValidDiagonalSuccessor(diagonal) && !crossesFace(current, diagonal) && isCornerOpen(current, diagonal);
    }

    // Vanilla rounds up above half a block, into a low ceiling. On a ladder start in its cell
    @Override
    public PathNode getStart() {
        BlockPos feet = entity.getBlockPos();
        if(isLadderCell(feet.getX(), feet.getY(), feet.getZ()))
            return getStart(feet);
        PathNode start = super.getStart();
        PathNode middle = getStart(feet);
        if(start.penalty >= 0) {
            // Over air vanilla starts under a body corner. From the middle, one on a bed's edge steps off it first
            boolean offTheMiddle = start.x != feet.getX() || start.z != feet.getZ();
            return offTheMiddle && middle.type != PathNodeType.OPEN && middle.penalty >= 0 ? middle : start;
        }
        if(middle.penalty >= 0)
            return middle;
        // On a flower pot the floor is that of the cell above
        PathNode above = getStart(feet.up());
        if(above.penalty >= 0 && Math.abs(floorAt(feet.getX(), feet.getY() + 1, feet.getZ()) - entity.getY()) < 0.01)
            return above;
        // Pushed onto a sill: start from a clear floor beside or one down
        for(Direction side : Direction.Type.HORIZONTAL) {
            BlockPos level = feet.offset(side);
            for(int down = 0; down <= 1; down++) {
                PathNode beside = getStart(level.down(down));
                if(beside.type == PathNodeType.WALKABLE && !crossesFace(middle, getNode(level)))
                    return beside;
            }
        }
        return middle;
    }

    // A ladder column has to end on a floor
    private boolean reachesFloor(int x, int y, int z) {
        if(!isClimbable(x, y, z))
            y--;
        while(isClimbable(x, y, z))
            y--;
        return coversMiddle(shapeAt(context, x, y, z), 0);
    }

    private int addStep(PathNode from, PathNode[] successors, int count, int x, int y, int z) {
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
        if(isShutHatch(x, y, z))
            node.penalty = Math.max(node.penalty, OPENABLE_PENALTY);
        if(!canPassBetween(from, node))
            return count;
        successors[count] = node;
        return count + 1;
    }

    // Not through a face a block stands across: ladder panel, open trapdoor, table
    private boolean canPassBetween(PathNode from, PathNode to) {
        return !crossesFace(from, to) && clears(from, to);
    }

    // Between different floors the lower cell needs headroom at the higher one's level
    private boolean clears(PathNode from, PathNode to) {
        double fromFloor = floorAt(from.x, from.y, from.z);
        double toFloor = floorAt(to.x, to.y, to.z);
        PathNode low = fromFloor < toFloor ? from : to;
        return fromFloor == toFloor || from.x == to.x && from.z == to.z || headFits(context, low.x, low.y, low.z, entity, Math.max(fromFloor, toFloor));
    }

    // Where feet stand, on a low piece or a bucket too. A board over a pit rests on its cell's bottom, not the pit floor
    public static double floorY(BlockView world, BlockPos cell, double step) {
        VoxelShape own = world.getBlockState(cell).getCollisionShape(world, cell);
        double floor = getFeetY(world, cell);
        if(own.isEmpty())
            return floor;
        double top = own.getMax(Direction.Axis.Y);
        if(top > step && (top >= 1 || !coversMiddle(own, 0)))
            return floor;
        BlockPos under = cell.down();
        return (world.getBlockState(under).getCollisionShape(world, under).isEmpty() ? cell.getY() : floor) + top;
    }

    // A diagonal needs one of the two side cells open
    private boolean isCornerOpen(PathNode from, PathNode to) {
        PathNode east = getNode(to.x, from.y, from.z);
        PathNode south = getNode(from.x, from.y, to.z);
        return isLevel(from, to) && (isOpenVia(from, east, to) || isOpenVia(from, south, to));
    }

    private boolean isOpenVia(PathNode from, PathNode corner, PathNode to) {
        return !crossesFace(from, corner) && !crossesFace(corner, to);
    }

    // Diagonals only on level ground, else it hangs off a ladder or catches a beam
    private boolean isLevel(PathNode from, PathNode to) {
        double floor = floorAt(from.x, from.y, from.z);
        return floorAt(to.x, to.y, to.z) == floor && floorAt(to.x, from.y, from.z) == floor && floorAt(from.x, from.y, to.z) == floor;
    }

    private double floorAt(int x, int y, int z) {
        return floorY(context.getWorld(), probe.set(x, y, z), entity.getStepHeight());
    }

    private boolean crossesFace(PathNode from, PathNode to) {
        int dx = to.x - from.x;
        int dz = to.z - from.z;
        return dx != 0 && crossesFace(from, to, dx > 0 ? Direction.EAST : Direction.WEST) || dz != 0 && crossesFace(from, to, dz > 0 ? Direction.SOUTH : Direction.NORTH);
    }

    private boolean crossesFace(PathNode from, PathNode to, Direction move) {
        return covers(from, move) || covers(to, move.getOpposite());
    }

    // Whether a shape stands across that side from a step up. Shut doors and hatches are passed to open them
    // From the floor, not the node: on a bed the node is the cell above
    private boolean covers(PathNode node, Direction face) {
        if(node.type == PathNodeType.WALKABLE_DOOR)
            return false;
        Direction.Axis across = face.rotateYClockwise().getAxis();
        double rise = floorAt(node.x, node.y, node.z) - node.y;
        for(int up = 0; up < rise + entity.getHeight(); up++) {
            if(isShutHatch(node.x, node.y + up, node.z))
                continue;
            BlockState state = stateAt(node.x, node.y + up, node.z);
            // The upper half turns after the lower, and a path is planned in between
            if(state.getBlock() instanceof DoorBlock && state.get(DoorBlock.HALF) == DoubleBlockHalf.UPPER)
                state = stateAt(node.x, node.y + up - 1, node.z);
            VoxelShape side = state.getCollisionShape(context.getWorld(), probe).getFace(face);
            if(side.getMin(Direction.Axis.Y) + up < rise + entity.getHeight() && side.getMax(Direction.Axis.Y) + up > rise + entity.getStepHeight() && side.getMax(across) - side.getMin(across) > 1 - entity.getWidth())
                return true;
        }
        return false;
    }

    private BlockState stateAt(int x, int y, int z) {
        return context.getBlockState(probe.set(x, y, z));
    }

    private VoxelShape shapeAt(PathContext context, int x, int y, int z) {
        return context.getBlockState(probe.set(x, y, z)).getCollisionShape(context.getWorld(), probe);
    }

    // The tag holds shapeless vines too
    private boolean isClimbable(int x, int y, int z) {
        return stateAt(x, y, z).isIn(BlockTags.CLIMBABLE) && !shapeAt(context, x, y, z).isEmpty();
    }

    private boolean isPassable(int x, int y, int z) {
        return isClimbable(x, y, z) || shapeAt(context, x, y, z).isEmpty() || Openable.of(stateAt(x, y, z), stateAt(x, y - 1, z)) == Openable.HATCH;
    }

    // Gates and large doors are walkable over a floor, many Dale gates hang in the air
    @Override
    public PathNodeType getDefaultNodeType(PathContext context, int x, int y, int z) {
        PathNodeType type = super.getDefaultNodeType(context, x, y, z);
        if(type != PathNodeType.FENCE && type != PathNodeType.BLOCKED)
            return type;
        BlockState state = context.getBlockState(probe.set(x, y, z));
        Openable kind = Openable.of(state);
        if(kind != Openable.GATE && kind != Openable.LARGE_DOOR || Openable.isOpen(state))
            return type;
        BlockState below = context.getBlockState(probe.set(x, y - 1, z));
        boolean floor = !shapeAt(context, x, y - 1, z).isEmpty()
                && !(Openable.of(below) == Openable.GATE || below.isIn(BlockTags.FENCES) || below.isIn(BlockTags.WALLS));
        return floor ? PathNodeType.WALKABLE_DOOR : type;
    }

    // A large door's upper cells are headroom, not floor
    @Override
    public PathNodeType getNodeType(PathContext context, int x, int y, int z, MobEntity mob) {
        PathNodeType type = super.getNodeType(context, x, y, z, mob);
        if(type == PathNodeType.WALKABLE_DOOR && Openable.of(context.getBlockState(probe.set(x, y, z))) == Openable.LARGE_DOOR
                && Openable.of(context.getBlockState(probe.set(x, y - 1, z))) == Openable.LARGE_DOOR)
            return PathNodeType.BLOCKED;
        if(type != PathNodeType.DANGER_TRAPDOOR && type != PathNodeType.WALKABLE)
            return type;
        VoxelShape own = shapeAt(context, x, y, z);
        VoxelShape below = shapeAt(context, x, y - 1, z);
        // Vanilla takes a trapdoor leaf, ladder panel or composter rim for a floor
        if(!coversMiddle(own, 0) && !holdsUp(below, mob.getWidth()))
            return PathNodeType.OPEN;
        // Vanilla walks through furniture short of a whole cube
        return type == PathNodeType.WALKABLE && (inColumn(own, mob.getWidth(), 1 - EDGE, 1) || !headFits(context, x, y, z, mob, floorY(context.getWorld(), probe.set(x, y, z), mob.getStepHeight()))) ? PathNodeType.BLOCKED : type;
    }

    private static boolean holdsUp(VoxelShape shape, double width) {
        if(!coversMiddle(shape, 0))
            return false;
        double top = shape.getMax(Direction.Axis.Y);
        return inColumn(shape, width, top - EDGE, top);
    }

    private static boolean inColumn(VoxelShape shape, double width, double from, double to) {
        return VoxelShapes.matchesAnywhere(shape, VoxelShapes.cuboid(0.5 - width / 2, from, 0.5 - width / 2, 0.5 + width / 2, to, 0.5 + width / 2), BooleanBiFunction.AND);
    }

    // Vanilla checks whole cells, but on a crate or gate the head can reach a third
    private boolean headFits(PathContext context, int x, int y, int z, MobEntity mob, double feet) {
        double head = feet - y + mob.getHeight();
        for(int up = 1; up < head; up++) {
            VoxelShape shape = shapeAt(context, x, y + up, z);
            if(!shape.isEmpty() && up + shape.getMin(Direction.Axis.Y) < head && coversMiddle(shape, mob.getWidth()))
                return false;
        }
        return true;
    }

    private static boolean coversMiddle(VoxelShape shape, double width) {
        return shape.getMin(Direction.Axis.X) < 0.5 + width / 2 && shape.getMax(Direction.Axis.X) > 0.5 - width / 2
                && shape.getMin(Direction.Axis.Z) < 0.5 + width / 2 && shape.getMax(Direction.Axis.Z) > 0.5 - width / 2;
    }

    private boolean isShutHatch(int x, int y, int z) {
        BlockState state = stateAt(x, y, z);
        return Openable.of(state, stateAt(x, y - 1, z)) == Openable.HATCH && !Openable.isOpen(state);
    }

    // Above the top needs a floor to step off onto
    private boolean isLadderCell(int x, int y, int z) {
        boolean here = isClimbable(x, y, z);
        if(!here && !isClimbable(x, y - 1, z))
            return false;
        if(!isPassable(x, y, z) || !isPassable(x, y + 1, z))
            return false;
        return here || hasLanding(x, y, z);
    }

    // Only climbed if there is somewhere to stand at its top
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
}
