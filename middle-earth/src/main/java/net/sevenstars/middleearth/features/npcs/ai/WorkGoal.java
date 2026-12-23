package net.sevenstars.middleearth.features.npcs.ai;

import net.minecraft.block.BlockState;
import net.minecraft.command.argument.EntityAnchorArgumentType.EntityAnchor;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.sevenstars.middleearth.features.npcs.NpcEntity;
import net.sevenstars.middleearth.features.npcs.NpcSchedule;
import net.sevenstars.middleearth.features.npcs.classes.data.StationKind;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.List;
import java.util.Optional;

// Faces its station and strokes it in work hours, only for jobs with station kinds. Nothing is made
// A stall is linked by its animal's cell: the floor under it is worked while an animal is about
// A goal since the look control turns back after two ticks
public class WorkGoal extends Goal {
    // Ticks
    private static final int BOUT = 100, BOUT_SPREAD = 100;
    private static final int STROKE = 30, STROKE_SPREAD = 10;
    // Blocks from a stall in which an animal counts
    private static final int STALL_REACH = 3;

    private final NpcEntity npc;
    private @Nullable BlockPos link;
    // Block struck: the link, or a stall's floor
    private @Nullable BlockPos block;
    private long end, next;

    public WorkGoal(NpcEntity npc) {
        this.npc = npc;
        setControls(EnumSet.of(Control.MOVE, Control.LOOK));
    }

    // One try in three, leaving pauses to glance at passers-by
    @Override
    public boolean canStart() {
        if(!npc.isOncePerSecondTick() || npc.getRandom().nextInt(3) != 0 || npc.getTarget() != null || npc.hasVehicle())
            return false;
        // The anchor is the link only once setHome moved it
        Optional<BlockPos> current = NpcSchedule.link(npc);
        if(current.isEmpty() || !npc.getPositionTarget().equals(current.get()) || !npc.isInPositionTargetRange())
            return false;
        List<StationKind> stations = npc.getJob().map(job -> job.value().stations()).orElse(List.of());
        if(stations.isEmpty())
            return false;
        link = current.get();
        World world = npc.getEntityWorld();
        // A stall is a cell with no collision, air or water or grass
        boolean stall = stations.contains(StationKind.STALL) && world.getBlockState(link).getCollisionShape(world, link).isEmpty();
        if(stall && world.getEntitiesByClass(AnimalEntity.class, new Box(link).expand(STALL_REACH), Entity::isAlive).isEmpty())
            return false;
        block = stall ? link.down() : link;
        return !world.getBlockState(block).isAir();
    }

    @Override
    public boolean shouldContinue() {
        return npc.getEntityWorld().getTime() < end && npc.getTarget() == null && npc.hasPositionTarget() && npc.getPositionTarget().equals(link)
                && npc.isInPositionTargetRange() && !npc.getEntityWorld().getBlockState(block).isAir();
    }

    @Override
    public void start() {
        npc.getNavigation().stop();
        // Head and body turn at once
        npc.lookAt(EntityAnchor.EYES, Vec3d.ofCenter(link));
        npc.setBodyYaw(npc.getYaw());
        long now = npc.getEntityWorld().getTime();
        end = now + BOUT + npc.getRandom().nextInt(BOUT_SPREAD + 1);
        next = now + STROKE;
    }

    // World time, as goal ticks are every second tick
    @Override
    public void tick() {
        Vec3d at = Vec3d.ofCenter(link);
        npc.getLookControl().lookAt(at.x, at.y, at.z);
        ServerWorld world = getServerWorld(npc);
        if(world.getTime() < next)
            return;
        next = world.getTime() + STROKE + npc.getRandom().nextInt(STROKE_SPREAD + 1);
        npc.swingHand(Hand.MAIN_HAND);
        BlockState state = world.getBlockState(block);
        BlockSoundGroup sound = state.getSoundGroup();
        // As vanilla's mining hit
        world.playSound(null, block, sound.getHitSound(), SoundCategory.BLOCKS, (sound.getVolume() + 1) / 8, sound.getPitch() * 0.5f);
    }
}
