package net.sevenstars.of_beasts_and_wild_things.entity.raven;

import net.minecraft.entity.AnimationState;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.sevenstars.of_beasts_and_wild_things.entity.bird.FlyAboutGoal;
import net.sevenstars.of_beasts_and_wild_things.entity.bird.FlyingBirdEntity;

// Ravens of Erebor: hop about on the ground, rest in trees now and then and sleep in them
public class RavenEntity extends FlyingBirdEntity {
    private static final byte HOP_STATUS = 77;
    // long enough to come down from a hop off a ledge
    private static final int HOP_TICKS = 14;

    // client only
    final AnimationState hopState = new AnimationState();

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
        this.goalSelector.add(4, new FlyAboutGoal(this, 400));
        this.goalSelector.add(5, new ForageGoal(this));
        this.goalSelector.add(6, new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
        this.goalSelector.add(7, new LookAroundGoal(this));
    }

    @Override
    protected int pickVariant(ServerWorldAccess world) {
        return RavenVariant.WEIGHTS.get(this.random).ordinal();
    }

    public RavenVariant getVariant() {
        return RavenVariant.byId(this.variantId());
    }

    // a two-footed bound
    void hop(Vec3d target) {
        Vec3d way = target.subtract(this.getEntityPos()).getHorizontal();
        Vec3d push = way.normalize().multiply(Math.min(0.095, way.length() / 4.0));
        float yaw = way.getYawAndPitch().y;
        this.setYaw(yaw);
        this.setBodyYaw(yaw);
        // higher when the last one ended against a block
        this.setVelocity(push.x, this.horizontalCollision ? 0.42 : 0.16, push.z);
        this.getEntityWorld().sendEntityStatus(this, HOP_STATUS);
    }

    @Override
    public void handleStatus(byte status) {
        if (status == HOP_STATUS) this.hopState.start(this.age);
        else super.handleStatus(status);
    }

    @Override
    public void tick() {
        super.tick();
        // gravity is off while it flies along a path, so taking off cuts a hop short
        if (this.hasNoGravity() || this.hopState.getTimeInMilliseconds(this.age) >= HOP_TICKS * 50) this.hopState.stop();
    }

    @Override
    public float getSoundPitch() {
        return super.getSoundPitch() * 0.6F;
    }
}
