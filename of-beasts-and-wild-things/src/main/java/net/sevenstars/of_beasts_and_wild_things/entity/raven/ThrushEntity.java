package net.sevenstars.of_beasts_and_wild_things.entity.raven;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.world.World;
import net.sevenstars.of_beasts_and_wild_things.entity.bird.FlyingBirdEntity;

// The old thrush of Erebor: a small spotted songbird on the raven's model, bolder than the ravens
public class ThrushEntity extends FlyingBirdEntity {
    public ThrushEntity(EntityType<? extends AnimalEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createThrushAttributes() {
        return AnimalEntity.createAnimalAttributes()
                .add(EntityAttributes.MAX_HEALTH, 3.0)
                .add(EntityAttributes.FLYING_SPEED, 0.5)
                .add(EntityAttributes.MOVEMENT_SPEED, 0.2);
    }

    @Override
    protected void initGoals() {
        this.addEscapeGoals(1.3, 4.0F, 1.0, 1.4);
        this.addPerchingGoals(300, 6.0F);
    }
}
