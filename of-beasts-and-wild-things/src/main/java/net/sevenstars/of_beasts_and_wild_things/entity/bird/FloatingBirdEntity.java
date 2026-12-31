package net.sevenstars.of_beasts_and_wild_things.entity.bird;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FluidBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityStatuses;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.pathing.AmphibiousSwimNavigation;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;

// Birds that swim on the surface: swan, duck and goose
public abstract class FloatingBirdEntity extends BirdEntity {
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

    // starts the bite animation
    @Override
    public boolean tryAttack(ServerWorld world, Entity target) {
        world.sendEntityStatus(this, EntityStatuses.PLAY_ATTACK_SOUND);
        return super.tryAttack(world, target);
    }

    // banks count too, not just grass
    protected static boolean isShore(WorldAccess world, BlockPos pos) {
        BlockState below = world.getBlockState(pos.down());
        return below.isIn(BlockTags.DIRT) || below.isIn(BlockTags.SAND) || below.isOf(Blocks.GRAVEL);
    }

    protected void updateFloating() {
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
