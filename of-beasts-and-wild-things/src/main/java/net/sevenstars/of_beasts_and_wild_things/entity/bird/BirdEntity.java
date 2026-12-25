package net.sevenstars.of_beasts_and_wild_things.entity.bird;

import net.minecraft.entity.EntityData;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.sevenstars.of_beasts_and_wild_things.entity.EntityTypeTagsWT;
import org.jetbrains.annotations.Nullable;

public abstract class BirdEntity extends AnimalEntity {
    private static final TrackedData<Integer> VARIANT = DataTracker.registerData(BirdEntity.class, TrackedDataHandlerRegistry.INTEGER);

    protected BirdEntity(EntityType<? extends AnimalEntity> type, World world) {
        super(type, world);
    }

    public static boolean isThreat(LivingEntity entity) {
        return entity instanceof PlayerEntity || entity.getType().isIn(EntityTypeTagsWT.PREDATORS);
    }

    // birds of a single kind leave it at 0
    protected int pickVariant(ServerWorldAccess world) {
        return 0;
    }

    protected final int variantId() {
        return this.dataTracker.get(VARIANT);
    }

    protected final void setVariantId(int id) {
        this.dataTracker.set(VARIANT, id);
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(VARIANT, 0);
    }

    @Override
    protected void writeCustomData(WriteView view) {
        super.writeCustomData(view);
        view.putInt("Variant", this.variantId());
    }

    @Override
    protected void readCustomData(ReadView view) {
        super.readCustomData(view);
        // never negative, so each bird can wrap it to its own list
        this.setVariantId(view.getInt("Variant", 0) & 255);
    }

    @Override
    public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason reason, @Nullable EntityData data) {
        this.setVariantId(this.pickVariant(world));
        return super.initialize(world, difficulty, reason, data);
    }

    @Override
    public void tickMovement() {
        super.tickMovement();
        // flapping slows the fall
        Vec3d velocity = this.getVelocity();
        if (!this.isOnGround() && velocity.y < 0.0) this.setVelocity(velocity.multiply(1.0, 0.6, 1.0));
    }
}
