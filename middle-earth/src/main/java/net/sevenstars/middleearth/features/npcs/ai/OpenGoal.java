package net.sevenstars.middleearth.features.npcs.ai;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.DoorBlock;
import net.minecraft.block.FenceGateBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.sound.SoundCategory;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import net.sevenstars.middleearth.block.special.LargeDoorBlock;
import net.sevenstars.middleearth.features.npcs.NpcEntity;
import net.sevenstars.middleearth.features.npcs.pathing.NpcPathNodeMaker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Opens the next shut door, large door, gate or hatch on the path and shuts it again once the npc is through
public class OpenGoal extends Goal {
    private static final Logger LOG = LoggerFactory.getLogger("OpenGoal");

    // Further than this from the cell it entered without crossing, the npc has turned away
    private static final double GONE_DISTANCE = 2.5;

    private final NpcEntity npc;
    // The next step's cell and whether it is a climb through a hatch, found by canStart
    private BlockPos next;
    private boolean hatch;
    // What this goal opened, a large door by its origin, with the cell the path entered and where the npc stood then
    private BlockPos opened;
    private Block block;
    private BlockPos entered;
    private Vec3d from;

    public OpenGoal(NpcEntity npc) {
        this.npc = npc;
    }

    @Override
    public boolean canStart() {
        Path path = npc.getNavigation().getCurrentPath();
        if(path == null || path.isFinished())
            return false;
        int index = path.getCurrentNodeIndex();
        next = path.getNodePos(index);
        World world = npc.getEntityWorld();
        BlockState state = world.getBlockState(next);
        // A hatch is opened to climb up through it or to step down onto the ladder under it, not to walk across
        hatch = NpcPathNodeMaker.isHatch(state, world.getBlockState(next.down()))
                && (index > 0 && path.getNodePos(index - 1).equals(next.down()) || index + 1 < path.getLength() && path.getNodePos(index + 1).equals(next.down()));
        if(!hatch && !(state.getBlock() instanceof DoorBlock && DoorBlock.canOpenByHand(state) || state.getBlock() instanceof FenceGateBlock || state.getBlock() instanceof LargeDoorBlock))
            return false;
        return !state.get(Properties.OPEN);
    }

    @Override
    public boolean shouldContinue() {
        return opened != null;
    }

    @Override
    public boolean shouldRunEveryTick() {
        return true;
    }

    @Override
    public void start() {
        World world = npc.getEntityWorld();
        BlockState state = world.getBlockState(next);
        if(!set(world, state, next, true))
            return;
        opened = state.getBlock() instanceof LargeDoorBlock large ? large.getOrigin(next, state) : next;
        block = state.getBlock();
        entered = next;
        from = npc.getEntityPos();
    }

    // Shuts it behind the npc: once it has crossed the cell it entered, the walk is over or it has gone off elsewhere, and its body is out of the way
    @Override
    public void tick() {
        if(opened == null)
            return;
        Vec3d middle = new Vec3d(entered.getX() + 0.5, entered.getY() + 0.5, entered.getZ() + 0.5);
        Vec3d now = npc.getEntityPos();
        double across = hatch ? (middle.y - from.y) * (middle.y - now.y) : (middle.x - from.x) * (middle.x - now.x) + (middle.z - from.z) * (middle.z - now.z);
        if(across < 0 || npc.getNavigation().isIdle() || now.squaredDistanceTo(middle) > GONE_DISTANCE * GONE_DISTANCE)
            shut(false);
    }

    @Override
    public void stop() {
        if(opened != null)
            shut(true);
    }

    // Shuts it unless someone is in the way, the npc included: standing in the doorway cell, or where the shut leaf would be.
    // Waits for them to move while the npc is near, leaves it open once the npc is gone or the goal is over
    private void shut(boolean ending) {
        World world = npc.getEntityWorld();
        BlockState state = world.getBlockState(opened);
        if(state.getBlock() == block && state.get(Properties.OPEN)) {
            Box area = state.getBlock() instanceof LargeDoorBlock large ? large.getShutBox(opened, state)
                    : new Box(opened).stretch(0, state.getBlock() instanceof DoorBlock ? 1 : 0, 0);
            if(world.getEntitiesByClass(LivingEntity.class, area, other -> area.contains(other.getEntityPos()) || hits(world, state, area, other.getBoundingBox())).isEmpty())
                set(world, state, opened, false);
            else if(!ending && npc.getEntityPos().squaredDistanceTo(entered.getX() + 0.5, entered.getY() + 0.5, entered.getZ() + 0.5) <= GONE_DISTANCE * GONE_DISTANCE)
                return;
            else
                LOG.debug("left {} open at {}, someone is in the way", block, opened);
        }
        opened = null;
    }

    // Whether the thing, shut, would overlap the box; a large door fills the cells of its leaves
    private boolean hits(World world, BlockState state, Box area, Box other) {
        if(state.getBlock() instanceof LargeDoorBlock)
            return area.intersects(other);
        for(BlockPos cell : BlockPos.iterate(BlockPos.ofFloored(area.minX, area.minY, area.minZ), BlockPos.ofFloored(area.maxX - 1e-6, area.maxY - 1e-6, area.maxZ - 1e-6)))
            for(Box part : world.getBlockState(cell).with(Properties.OPEN, false).getCollisionShape(world, cell).offset(cell.getX(), cell.getY(), cell.getZ()).getBoundingBoxes())
                if(part.intersects(other))
                    return true;
        return false;
    }

    private boolean set(World world, BlockState state, BlockPos pos, boolean open) {
        Block target = state.getBlock();
        if(target instanceof LargeDoorBlock large) {
            if(!large.setOpen(npc, world, state, pos, open))
                return false;
        } else if(target instanceof DoorBlock door) {
            door.setOpen(npc, world, state, pos, open);
        } else if(target instanceof FenceGateBlock gate) {
            world.setBlockState(pos, state.with(FenceGateBlock.OPEN, open), Block.NOTIFY_LISTENERS | Block.REDRAW_ON_MAIN_THREAD);
            world.playSound(npc, pos, open ? gate.type.fenceGateOpen() : gate.type.fenceGateClose(), SoundCategory.BLOCKS, 1.0f, world.getRandom().nextFloat() * 0.1f + 0.9f);
            world.emitGameEvent(npc, open ? GameEvent.BLOCK_OPEN : GameEvent.BLOCK_CLOSE, pos);
        } else if(target instanceof TrapdoorBlock trapdoor) {
            world.setBlockState(pos, state.with(TrapdoorBlock.OPEN, open), Block.NOTIFY_LISTENERS | Block.REDRAW_ON_MAIN_THREAD);
            trapdoor.playToggleSound(null, world, pos, open);
        }
        LOG.debug("{} {} at {}", open ? "opened" : "shut", target, pos);
        return true;
    }
}
