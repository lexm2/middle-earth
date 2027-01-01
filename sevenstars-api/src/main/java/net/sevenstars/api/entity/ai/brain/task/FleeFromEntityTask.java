package net.sevenstars.api.entity.ai.brain.task;

import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.FuzzyTargeting;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.WalkTarget;
import net.minecraft.entity.ai.brain.task.MultiTickTask;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.function.Predicate;

public class FleeFromEntityTask<E extends PathAwareEntity> extends MultiTickTask<E> {
    private final TargetPredicate threat;
    private final int distance;
    private final float speed;
    private Vec3d lastThreatPos;

    public FleeFromEntityTask(Predicate<LivingEntity> threat, int distance, float speed) {
        super(Map.of(), 100, 120);

        this.threat = TargetPredicate.createNonAttackable().ignoreVisibility()
                .setPredicate((living, world) -> EntityPredicates.EXCEPT_CREATIVE_OR_SPECTATOR.test(living) && threat.test(living));
        this.distance = distance;
        this.speed = speed;
    }

    private boolean seesThreat(ServerWorld world, E entity) {
        LivingEntity nearest = world.getClosestEntity(LivingEntity.class, threat, entity, entity.getX(), entity.getY(), entity.getZ(), entity.getBoundingBox().expand(distance));
        if (nearest != null) lastThreatPos = nearest.getEntityPos();
        return nearest != null;
    }

    @Override
    protected boolean shouldRun(ServerWorld world, E pathAwareEntity) {
        return seesThreat(world, pathAwareEntity);
    }

    protected void run(ServerWorld serverWorld, E pathAwareEntity, long l) {
        pathAwareEntity.getBrain().forget(MemoryModuleType.WALK_TARGET);
        pathAwareEntity.setPose(EntityPose.SHOOTING);
    }

    protected void finishRunning(ServerWorld serverWorld, E pathAwareEntity, long l) {
        pathAwareEntity.setPose(EntityPose.STANDING);
    }

    @Override
    protected boolean shouldKeepRunning(ServerWorld world, E entity, long time) {
        return true;
    }

    protected void keepRunning(ServerWorld serverWorld, E pathAwareEntity, long l) {
        if (pathAwareEntity.getNavigation().isIdle()) {
            Vec3d vec3d = this.findTarget(pathAwareEntity, serverWorld);
            if (vec3d != null) {
                pathAwareEntity.getBrain().remember(MemoryModuleType.WALK_TARGET, new WalkTarget(vec3d, this.speed, 0));
            }
        }
    }

    @Nullable
    private Vec3d findTarget(E entity, ServerWorld world) {
        // out of sight it still runs from where the threat was last
        int range = seesThreat(world, entity) ? distance : 7;
        return FuzzyTargeting.findFrom(entity, range, 4, lastThreatPos);
    }
}
