package net.sevenstars.of_beasts_and_wild_things.entity.waterfowl;

import net.minecraft.block.BlockState;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.EscapeDangerGoal;
import net.minecraft.entity.ai.goal.FleeEntityGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.sevenstars.of_beasts_and_wild_things.entity.EntityTypeTagsWT;
import net.sevenstars.of_beasts_and_wild_things.item.ItemsWT;
import net.sevenstars.of_beasts_and_wild_things.sound.SoundEventWT;

import java.util.List;

// Shy: keeps away from predators, and from players unless they hold seeds
public class DuckEntity extends WaterfowlEntity {
    // saved by position, add new ones at the end
    private static final List<WaterfowlVariant> VARIANTS = List.of(WaterfowlVariant.WHITE_DUCK, WaterfowlVariant.MALLARD_DRAKE, WaterfowlVariant.MALLARD_HEN);

    public DuckEntity(EntityType<? extends AnimalEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createDuckAttributes() {
        return AnimalEntity.createAnimalAttributes()
            .add(EntityAttributes.MAX_HEALTH, 4.0)
            .add(EntityAttributes.MOVEMENT_SPEED, 0.25);
    }

    @Override
    protected void initGoals() {
        super.initGoals();
        this.goalSelector.add(1, new EscapeDangerGoal(this, 1.4));
        this.goalSelector.add(2, new FleeEntityGoal<>(this, PlayerEntity.class, 6.0F, 1.0, 1.4,
                player -> !player.isHolding(this::isBreedingItem)));
        this.goalSelector.add(2, new FleeEntityGoal<>(this, LivingEntity.class, 8.0F, 1.0, 1.4,
                threat -> threat.getType().isIn(EntityTypeTagsWT.PREDATORS)));
    }

    @Override
    protected List<WaterfowlVariant> variants() {
        return VARIANTS;
    }

    @Override
    protected Item egg() {
        return ItemsWT.DUCK_EGG;
    }

    @Override
    protected double draught() {
        return 0.26;
    }

    @Override
    protected boolean laysEggs() {
        return getVariant() != WaterfowlVariant.MALLARD_DRAKE;
    }

    // vanilla mobs ignore players on Peaceful
    @Override
    public boolean canTarget(LivingEntity target) {
        return target.canTakeDamage();
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEventWT.DUCK_IDLE;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEventWT.DUCK_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEventWT.DUCK_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(SoundEvents.ENTITY_CHICKEN_STEP, 0.15F, 1.0F);
    }
}
