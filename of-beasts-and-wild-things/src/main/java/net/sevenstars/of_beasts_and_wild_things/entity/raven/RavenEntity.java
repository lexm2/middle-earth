package net.sevenstars.of_beasts_and_wild_things.entity.raven;

import net.minecraft.entity.EntityData;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.goal.FlyGoal;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.sevenstars.of_beasts_and_wild_things.entity.bird.FlyingBirdEntity;
import org.jetbrains.annotations.Nullable;

// Ravens of Erebor: hop about on the ground and now and then fly to a new spot
public class RavenEntity extends FlyingBirdEntity {
    private static final TrackedData<Integer> VARIANT = DataTracker.registerData(RavenEntity.class, TrackedDataHandlerRegistry.INTEGER);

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
        FlyGoal fly = new FlyGoal(this, 1.0);
        fly.setChance(400);
        this.goalSelector.add(3, fly);
        this.goalSelector.add(4, new WanderAroundFarGoal(this, 1.0));
        this.goalSelector.add(5, new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
        this.goalSelector.add(6, new LookAroundGoal(this));
    }

    @Override
    public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason reason, @Nullable EntityData data) {
        this.dataTracker.set(VARIANT, RavenVariant.random(this.random).ordinal());
        return super.initialize(world, difficulty, reason, data);
    }

    public RavenVariant getVariant() {
        return RavenVariant.byId(this.dataTracker.get(VARIANT));
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(VARIANT, 0);
    }

    @Override
    protected void writeCustomData(WriteView view) {
        super.writeCustomData(view);
        view.putInt("Variant", this.getVariant().ordinal());
    }

    @Override
    protected void readCustomData(ReadView view) {
        super.readCustomData(view);
        this.dataTracker.set(VARIANT, view.getInt("Variant", 0));
    }
}
