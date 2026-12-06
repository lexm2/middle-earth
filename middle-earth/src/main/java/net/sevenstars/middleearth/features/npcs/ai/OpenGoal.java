package net.sevenstars.middleearth.features.npcs.ai;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;
import net.sevenstars.middleearth.features.npcs.NpcEntity;
import net.sevenstars.middleearth.features.npcs.pathing.Openable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Opens the next shut door, large door, gate or hatch on the path and shuts it again once the npc has been through
public class OpenGoal extends Goal {
    private static final Logger LOG = LoggerFactory.getLogger("OpenGoal");

    // Further than this from the cell it entered, the npc has turned away
    private static final double GONE_DISTANCE = 2.5;

    private final NpcEntity npc;
    // The shut thing's cell, found by canStart
    private BlockPos next;
    // What this goal opened, a large door by its origin, with the cell the path entered and whether the npc has been in it
    private BlockPos opened;
    private Openable kind;
    private Block block;
    private BlockPos entered;
    private boolean been;

    public OpenGoal(NpcEntity npc) {
        this.npc = npc;
    }

    @Override
    public boolean canStart() {
        next = shutAhead();
        return next != null;
    }

    private BlockPos shutAhead() {
        Path path = npc.getNavigation().getCurrentPath();
        return path == null || path.isFinished() ? null : shutAhead(path);
    }

    // The next node's, or the one the npc stands in: started in a doorway, the walk is past the door's node with the leaf shut on the far side
    private BlockPos shutAhead(Path path) {
        int index = path.getCurrentNodeIndex();
        if(isShut(path, index))
            return path.getNodePos(index);
        return index > 0 && npc.getBlockPos().equals(path.getNodePos(index - 1)) && isShut(path, index - 1) ? path.getNodePos(index - 1) : null;
    }

    private boolean isShut(Path path, int index) {
        BlockPos at = path.getNodePos(index);
        World world = npc.getEntityWorld();
        BlockState state = world.getBlockState(at);
        Openable kind = Openable.of(state, world.getBlockState(at.down()));
        if(kind == null || state.get(Properties.OPEN))
            return false;
        // A hatch is opened to climb up through it or to step down onto the ladder under it, not to walk across
        return kind != Openable.HATCH || index > 0 && path.getNodePos(index - 1).equals(at.down()) || index + 1 < path.getLength() && path.getNodePos(index + 1).equals(at.down());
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
        Openable thing = Openable.of(state, world.getBlockState(next.down()));
        if(!thing.setOpen(npc, world, state, next, true))
            return;
        LOG.debug("opened {} at {}", state.getBlock(), next);
        opened = thing.anchor(next, state);
        kind = thing;
        block = state.getBlock();
        entered = next;
        been = false;
    }

    // Shuts it once the npc has been in the opening and is out of it again, or its walk is over or it has gone off elsewhere, or the walk now waits at another shut one, as at the other leaf of a pair
    @Override
    public void tick() {
        if(opened == null)
            return;
        Box area = area();
        if(area == null) {
            opened = null;
            return;
        }
        boolean inside = area.contains(npc.getEntityPos());
        been |= inside;
        if(!inside && (been || npc.getNavigation().isIdle() || isGone() || waitsAtAnother()))
            shut(area, false);
    }

    private boolean waitsAtAnother() {
        BlockPos ahead = shutAhead();
        return ahead != null && !ahead.equals(entered);
    }

    @Override
    public void stop() {
        if(opened != null) {
            Box area = area();
            if(area != null)
                shut(area, true);
            opened = null;
        }
    }

    private boolean isGone() {
        return npc.getEntityPos().squaredDistanceTo(entered.getX() + 0.5, entered.getY() + 0.5, entered.getZ() + 0.5) > GONE_DISTANCE * GONE_DISTANCE;
    }

    // Where the shut thing stands, null when what was opened is no longer there or no longer open
    private Box area() {
        BlockState state = npc.getEntityWorld().getBlockState(opened);
        if(state.getBlock() != block || !state.get(Properties.OPEN))
            return null;
        return kind.shutBox(opened, state);
    }

    // Shuts it unless someone stands in the opening; keeps trying while the npc is near, leaves it open once the npc is gone or the goal is over
    private void shut(Box area, boolean ending) {
        World world = npc.getEntityWorld();
        if(world.getEntitiesByClass(LivingEntity.class, area, other -> area.contains(other.getEntityPos())).isEmpty()) {
            kind.setOpen(npc, world, world.getBlockState(opened), opened, false);
            LOG.debug("shut {} at {}", block, opened);
        } else if(!ending && !isGone())
            return;
        else
            LOG.debug("left {} open at {}, someone is in it", block, opened);
        opened = null;
    }
}
