package net.sevenstars.of_beasts_and_wild_things.entity.bird;

import net.minecraft.block.FluidBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.pathing.AmphibiousSwimNavigation;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;

// Birds that swim on the surface: swan, duck and goose
public abstract class FloatingBirdEntity extends AnimalEntity {
    protected FloatingBirdEntity(EntityType<? extends AnimalEntity> type, World world) {
        super(type, world);
        this.setPathfindingPenalty(PathNodeType.WATER, 0F);
    }

    @Override
    protected EntityNavigation createNavigation(World world) {
        return new AmphibiousSwimNavigation(this, world);
    }

    @Override
    protected float getBaseWaterMovementSpeedMultiplier() {
        return 1.0F;
    }

    @Override
    public boolean canWalkOnFluid(FluidState state) {
        return state.isIn(FluidTags.WATER);
    }

    @Override
    protected void mobTick(ServerWorld world) {
        this.updateFloating();
        super.mobTick(world);
    }

    @Override
    public void tickMovement() {
        super.tickMovement();
        BirdMotion.glide(this);
    }

    private void updateFloating() {
        if (this.isTouchingWater()) {
            ShapeContext shapeContext = ShapeContext.of(this);
            if (!shapeContext.isAbove(FluidBlock.COLLISION_SHAPE, this.getBlockPos(), true)
                    || this.getEntityWorld().getFluidState(this.getBlockPos().up()).isIn(FluidTags.WATER)) {
                this.setVelocity(this.getVelocity().getX(), 0.1F, this.getVelocity().getZ());
            } else {
                this.setOnGround(true);
            }
        }
    }
}
