package net.sevenstars.middleearth.features.npcs.ai;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;
import net.sevenstars.middleearth.features.npcs.NpcEntity;
import net.sevenstars.middleearth.features.npcs.pathing.Openable;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Opens what is shut on the path and shuts it behind the npc
public class OpenGoal extends Goal {
    private static final Logger LOG = LoggerFactory.getLogger("OpenGoal");

    // Blocks from the entered cell that count as turned away
    private static final double GONE_DISTANCE = 2.5;

    private final NpcEntity npc;
    // Set by canStart
    private BlockPos next;
    // Null when nothing is open
    private @Nullable Opening opening;

    // Origin is the large door's, entered is the cell on the path
    private record Opening(BlockPos origin, Openable kind, Block block, BlockPos entered, boolean been) {
        Opening beenIn() {
            return new Opening(origin, kind, block, entered, true);
        }
    }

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

    // Also the last node: a walk started in a doorway is past it with the leaf still shut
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
        Openable kind = Openable.of(world, at);
        if(kind == null || Openable.isOpen(state))
            return false;
        // A hatch is opened to climb through, not to walk across
        return kind != Openable.HATCH || index > 0 && path.getNodePos(index - 1).equals(at.down()) || index + 1 < path.getLength() && path.getNodePos(index + 1).equals(at.down());
    }

    @Override
    public boolean shouldContinue() {
        return opening != null;
    }

    @Override
    public boolean shouldRunEveryTick() {
        return true;
    }

    @Override
    public void start() {
        World world = npc.getEntityWorld();
        BlockState state = world.getBlockState(next);
        Openable thing = Openable.of(world, next);
        if(!thing.setOpen(npc, world, state, next, true))
            return;
        LOG.debug("opened {} at {}", state.getBlock(), next);
        opening = new Opening(thing.anchor(next, state), thing, state.getBlock(), next, false);
    }

    // Also shuts when the walk waits at another one, as at the other leaf of a pair
    @Override
    public void tick() {
        if(opening == null)
            return;
        Box area = area();
        boolean inside = area != null && area.contains(npc.getEntityPos());
        if(inside)
            opening = opening.beenIn();
        if(area == null || !inside && (opening.been() || npc.getNavigation().isIdle() || isGone() || waitsAtAnother()))
            shut(area, false);
    }

    private boolean waitsAtAnother() {
        BlockPos ahead = shutAhead();
        return ahead != null && !ahead.equals(opening.entered());
    }

    @Override
    public void stop() {
        if(opening != null)
            shut(area(), true);
    }

    private boolean isGone() {
        BlockPos entered = opening.entered();
        return npc.getEntityPos().squaredDistanceTo(entered.getX() + 0.5, entered.getY() + 0.5, entered.getZ() + 0.5) > GONE_DISTANCE * GONE_DISTANCE;
    }

    // Null when the opened thing is gone or shut
    private @Nullable Box area() {
        BlockState state = npc.getEntityWorld().getBlockState(opening.origin());
        if(state.getBlock() != opening.block() || !Openable.isOpen(state))
            return null;
        return opening.kind().shutBox(opening.origin(), state);
    }

    // Retries while someone is in the way and the npc is near, else leaves it open
    private void shut(@Nullable Box area, boolean ending) {
        if(area != null) {
            World world = npc.getEntityWorld();
            BlockPos origin = opening.origin();
            if(world.getEntitiesByClass(LivingEntity.class, area, other -> area.contains(other.getEntityPos())).isEmpty()) {
                opening.kind().setOpen(npc, world, world.getBlockState(origin), origin, false);
                LOG.debug("shut {} at {}", opening.block(), origin);
            } else if(!ending && !isGone())
                return;
            else
                LOG.debug("left {} open at {}, someone is in it", opening.block(), origin);
        }
        opening = null;
    }
}
