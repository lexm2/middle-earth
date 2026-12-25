package net.sevenstars.of_beasts_and_wild_things.entity.heron;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.InterpolatedFlipFlop;
import net.minecraft.world.World;
import net.sevenstars.of_beasts_and_wild_things.entity.bird.FlyingBirdEntity;
import net.sevenstars.of_beasts_and_wild_things.entity.bird.WanderToWaterGoal;

// Grey heron: stands still in the shallows for long spells, steps slowly along the shore and
// flies off when a player or predator comes within ten blocks
public class HeronEntity extends FlyingBirdEntity {
    // client only: 0 folded .. 1 spread
    final InterpolatedFlipFlop wings = new InterpolatedFlipFlop(4);

    public HeronEntity(EntityType<? extends AnimalEntity> type, World world) {
        super(type, world);
        this.setPathfindingPenalty(PathNodeType.WATER, 0.0F);
        this.setPathfindingPenalty(PathNodeType.WATER_BORDER, 0.0F);
    }

    public static DefaultAttributeContainer.Builder createHeronAttributes() {
        return AnimalEntity.createAnimalAttributes()
                .add(EntityAttributes.MAX_HEALTH, 10.0)
                .add(EntityAttributes.FLYING_SPEED, 0.3)
                .add(EntityAttributes.MOVEMENT_SPEED, 0.18)
                .add(EntityAttributes.WATER_MOVEMENT_EFFICIENCY, 1.0);
    }

    @Override
    protected void initGoals() {
        this.addEscapeGoals(1.4, 10.0F, 1.2, 1.6);
        this.goalSelector.add(3, new WanderToWaterGoal(this, 0.6, 600));
        WanderAroundFarGoal stroll = new WanderAroundFarGoal(this, 0.6);
        stroll.setChance(600);
        this.goalSelector.add(4, stroll);
        this.goalSelector.add(5, new LookAtEntityGoal(this, PlayerEntity.class, 12.0F));
        this.goalSelector.add(6, new LookAroundGoal(this));
    }

    // long legs: a grown one wades through one block of water and only swims in deeper
    @Override
    public double getSwimHeight() {
        return this.isBaby() ? super.getSwimHeight() : 1.0;
    }

    @Override
    public float getSoundPitch() {
        return super.getSoundPitch() * 0.45F;
    }

    @Override
    public int getMinAmbientSoundDelay() {
        return 400;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getEntityWorld().isClient()) this.wings.tick(this.isInAir());
    }
}
