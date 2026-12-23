package net.sevenstars.middleearth.features.npcs.ai;

import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.sevenstars.middleearth.features.npcs.NpcEntity;

import org.jetbrains.annotations.Nullable;

public class StrollGoal extends WanderAroundFarGoal {
    // Blocks a search may cover, half the navigation's: a longer way is a detour to another floor
    private static final int LENGTH = 32;

    private final NpcEntity npc;

    public StrollGoal(NpcEntity npc) {
        super(npc, NpcEntity.WALK_SPEED);
        this.npc = npc;
    }

    // Vanilla checks the range before lifting a spot inside a wall onto the floor above
    @Override
    protected @Nullable Vec3d getWanderTarget() {
        Vec3d target = super.getWanderTarget();
        return target == null || npc.isInPositionTargetRange(BlockPos.ofFloored(target)) ? target : null;
    }

    // Vanilla walks a path that stops short, which climbs a ladder toward an unreachable cell and slides back
    @Override
    public void start() {
        Path path = npc.getNavigation().findPathTo(BlockPos.ofFloored(targetX, targetY, targetZ), 1, LENGTH);
        if(path != null && path.reachesTarget())
            npc.getNavigation().startMovingAlong(path, speed);
    }
}
