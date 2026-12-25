package net.sevenstars.of_beasts_and_wild_things.entity.raven;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.sevenstars.of_beasts_and_wild_things.entity.bird.FlyingBirdEntity;

// Ravens of Erebor: hop about on the ground and now and then fly to a new spot
public class RavenEntity extends FlyingBirdEntity {
    public RavenEntity(EntityType<? extends AnimalEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createRavenAttributes() {
        return AnimalEntity.createAnimalAttributes()
                .add(EntityAttributes.MAX_HEALTH, 6.0)
                .add(EntityAttributes.FLYING_SPEED, 0.4)
                .add(EntityAttributes.MOVEMENT_SPEED, 0.2);
    }

    @Override
    protected void initGoals() {
        this.addEscapeGoals(1.25, 6.0F, 1.0, 1.3);
        this.addPerchingGoals(400, new WanderAroundFarGoal(this, 1.0), 8.0F);
    }

    @Override
    protected int pickVariant(ServerWorldAccess world) {
        return RavenVariant.WEIGHTS.get(this.random).ordinal();
    }

    public RavenVariant getVariant() {
        return RavenVariant.byId(this.variantId());
    }

    @Override
    public float getSoundPitch() {
        return super.getSoundPitch() * 0.6F;
    }
}
