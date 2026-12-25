package net.sevenstars.api.entity.ai.brain.task;

import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.FuzzyTargeting;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.WalkTarget;
import net.minecraft.entity.ai.brain.task.MultiTickTask;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.Nullable;

import java.util.Comparator;
import java.util.Map;
import java.util.function.Predicate;

public class FleeFromEntityTask<E extends PathAwareEntity> extends MultiTickTask<E> {
    private final Predicate<LivingEntity> threat;
    private final int distance;
    private final float speed;

    public FleeFromEntityTask(Predicate<LivingEntity> threat, int distance, float speed) {
        super(Map.of(), 100, 120);

        this.threat = threat;
        this.distance = distance;
        this.speed = speed;
    }

    @Nullable
    private LivingEntity nearestThreat(ServerWorld world, E entity) {
        return world.getEntitiesByClass(LivingEntity.class, entity.getBoundingBox().expand(distance),
                        living -> living.isAlive() && EntityPredicates.EXCEPT_CREATIVE_OR_SPECTATOR.test(living) && threat.test(living))
                .stream().min(Comparator.comparingDouble(entity::squaredDistanceTo)).orElse(null);
    }

    @Override
    protected boolean shouldRun(ServerWorld world, E pathAwareEntity) {
        return nearestThreat(world, pathAwareEntity) != null;
    }

    protected void run(ServerWorld serverWorld, E pathAwareEntity, long l) {
        pathAwareEntity.getBrain().remember(MemoryModuleType.IS_PANICKING, true);
        pathAwareEntity.getBrain().forget(MemoryModuleType.WALK_TARGET);
        pathAwareEntity.setPose(EntityPose.SHOOTING);
    }

    protected void finishRunning(ServerWorld serverWorld, E pathAwareEntity, long l) {
        Brain<?> brain = pathAwareEntity.getBrain();
        brain.forget(MemoryModuleType.IS_PANICKING);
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
        LivingEntity nearest = nearestThreat(world, entity);
        if(nearest != null) {
            return FuzzyTargeting.findFrom(entity, distance, 4, nearest.getEntityPos());
        }

        return FuzzyTargeting.findTo(entity, 7, 4, entity.getEntityPos());
    }
}
