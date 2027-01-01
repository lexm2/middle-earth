package net.sevenstars.of_beasts_and_wild_things.entity.pheasant;

import com.mojang.serialization.Dynamic;
import net.minecraft.block.BlockState;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Util;
import net.minecraft.util.InterpolatedFlipFlop;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.sevenstars.of_beasts_and_wild_things.entity.EntitiesWT;
import net.sevenstars.of_beasts_and_wild_things.entity.bird.BirdEntity;
import org.jetbrains.annotations.Nullable;

public class PheasantEntity extends BirdEntity {
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState diggingAnimationState = new AnimationState();
    // client only, how far into each pose it is
    final InterpolatedFlipFlop digging = new InterpolatedFlipFlop(4), flapping = new InterpolatedFlipFlop(3);

    public PheasantEntity(EntityType<? extends AnimalEntity> entityType, World world) {
        super(entityType, world);
        this.getNavigation().setCanSwim(true);
    }

    public static DefaultAttributeContainer.Builder createPheasantAttributes() {
        return AnimalEntity.createAnimalAttributes()
                .add(EntityAttributes.MAX_HEALTH, 5.0)
                .add(EntityAttributes.MOVEMENT_SPEED, 0.2);
    }

    protected void mobTick(ServerWorld world) {
        Profiler profiler = Profilers.get();
        profiler.push("pheasantBrain");
        this.getBrain().tick(world, this);
        profiler.pop();
        profiler.push("pheasantActivityUpdate");
        PheasantBrain.updateActivities(this);
        profiler.pop();
        super.mobTick(world);
    }

    protected Brain<?> deserializeBrain(Dynamic<?> dynamic) {
        return PheasantBrain.create(this, dynamic);
    }

    public Brain<PheasantEntity> getBrain() {
        return (Brain<PheasantEntity>)super.getBrain();
    }

    @Override
    public boolean isBreedingItem(ItemStack stack) {
        return false;
    }

    @Nullable
    @Override
    public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
        PheasantEntity child = EntitiesWT.PHEASANT.create(world, SpawnReason.BREEDING);
        if (child != null) child.setVariantId(this.variantId());
        return child;
    }

    @Override
    protected int pickVariant(ServerWorldAccess world) {
        return Util.getRandom(PheasantEntityVariant.values(), this.random).ordinal();
    }

    @Override
    public void tickMovement() {
        super.tickMovement();

        if(this.getEntityWorld().isClient()) {
            setupAnimationStates();
        }
    }

    private void setupAnimationStates() {
        this.digging.tick(this.isInPose(EntityPose.DIGGING));
        this.flapping.tick(!this.isOnGround());
        if(this.isInPose(EntityPose.DIGGING)) {
            diggingAnimationState.startIfNotRunning(this.age);
        }
        else if(this.digging.getValue(1.0F) == 0.0F) {
            diggingAnimationState.stop();
        }

        if(this.isInPose(EntityPose.STANDING)) {
            idleAnimationState.startIfNotRunning(this.age);
        }
        else {
            idleAnimationState.stop();
        }
    }

    @Nullable
    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_PARROT_DEATH;
    }

    @Nullable
    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_PARROT_HURT;
    }
    @Override
    protected void playHurtSound(DamageSource damageSource) {
        this.playSound(this.getHurtSound(damageSource), 1.0f, 0.9f);
    }

    @Nullable
    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.ENTITY_PARROT_AMBIENT;
    }

    @Override
    public void playAmbientSound() {
        this.playSound(this.getAmbientSound(), 1.0f, 0.9f);
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(SoundEvents.ENTITY_CHICKEN_STEP, 0.15f, 0.9f);
    }

    public PheasantEntityVariant getVariant() {
        return PheasantEntityVariant.byId(this.variantId());
    }
}