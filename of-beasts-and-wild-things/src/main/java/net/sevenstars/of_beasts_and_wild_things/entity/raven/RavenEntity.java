package net.sevenstars.of_beasts_and_wild_things.entity.raven;

import net.minecraft.entity.AnimationState;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.sevenstars.of_beasts_and_wild_things.entity.bird.FlyingBirdEntity;
import org.jetbrains.annotations.Nullable;

// Ravens of Erebor: hop about on the ground, rest in trees now and then and sleep in them
public class RavenEntity extends FlyingBirdEntity {
    private static final byte HOP_STATUS = 77;
    // long enough to come down from a hop off a ledge
    private static final int HOP_TICKS = 14;

    // client only
    final AnimationState hopState = new AnimationState();
    // where it is hopping to, set by ForageGoal
    @Nullable
    Vec3d hopTarget;
    private int hopPause, hopAge = -HOP_TICKS;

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
        this.goalSelector.add(3, new RoostGoal(this));
        this.addPerchingGoals(400, new ForageGoal(this), 8.0F);
    }

    @Override
    protected int pickVariant(ServerWorldAccess world) {
        return RavenVariant.WEIGHTS.get(this.random).ordinal();
    }

    public RavenVariant getVariant() {
        return RavenVariant.byId(this.variantId());
    }

    @Override
    public void travel(Vec3d input) {
        if (this.hopTarget != null && this.isOnGround() && --this.hopPause <= 0) this.hop(this.hopTarget);
        super.travel(input);
    }

    // a two-footed bound, then a pause or now and then a second one right away
    private void hop(Vec3d target) {
        Vec3d way = target.subtract(this.getEntityPos()).getHorizontal();
        Vec3d push = way.normalize().multiply(Math.min(0.095, way.length() / 4.0));
        float yaw = (float) (MathHelper.atan2(way.z, way.x) * MathHelper.DEGREES_PER_RADIAN) - 90.0F;
        this.setYaw(yaw);
        this.setBodyYaw(yaw);
        // higher when the last one ended against a block
        this.setVelocity(push.x, this.horizontalCollision ? 0.42 : 0.16, push.z);
        this.hopPause = this.random.nextInt(4) == 0 ? 1 : 6 + this.random.nextInt(9);
        this.hopAge = this.age;
        this.getEntityWorld().sendEntityStatus(this, HOP_STATUS);
    }

    @Override
    public void handleStatus(byte status) {
        if (status == HOP_STATUS) {
            this.hopAge = this.age;
            this.hopState.start(this.age);
        } else super.handleStatus(status);
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.isHopping()) this.hopState.stop();
    }

    private boolean isHopping() {
        return this.age - this.hopAge < HOP_TICKS;
    }

    // the wings stay folded during a hop
    @Override
    public boolean isInAir() {
        return super.isInAir() && !this.isHopping();
    }

    @Override
    public float getSoundPitch() {
        return super.getSoundPitch() * 0.6F;
    }
}
