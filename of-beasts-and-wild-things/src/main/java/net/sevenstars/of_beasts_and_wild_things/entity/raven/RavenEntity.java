package net.sevenstars.of_beasts_and_wild_things.entity.raven;

import net.minecraft.entity.AnimationState;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.sevenstars.of_beasts_and_wild_things.entity.bird.FlyAboutGoal;
import net.sevenstars.of_beasts_and_wild_things.entity.bird.FlyingBirdEntity;

// Ravens of Erebor: hop about on the ground, rest in trees now and then and sleep in them
public class RavenEntity extends FlyingBirdEntity {
    private static final byte HOP_STATUS = 77;
    // long enough to come down from a hop off a ledge
    private static final int HOP_TICKS = 14;

    private Vec3d hopPush = Vec3d.ZERO;

    // client only
    final AnimationState hopState = new AnimationState();

    public RavenEntity(EntityType<? extends AnimalEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createRavenAttributes() {
        return AnimalEntity.createAnimalAttributes()
                .add(EntityAttributes.MAX_HEALTH, 6.0)
                .add(EntityAttributes.FLYING_SPEED, 0.4)
                .add(EntityAttributes.MOVEMENT_SPEED, 0.2)
                // caps the length of a path, and perches are up to 28 blocks off
                .add(EntityAttributes.FOLLOW_RANGE, 32.0);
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
        this.hopPush = way.normalize().multiply(Math.min(0.095, way.length() / 4.0));
        float yaw = way.getYawAndPitch().y;
        this.setYaw(yaw);
        this.setBodyYaw(yaw);
        this.setVelocity(this.hopPush.x, this.isLedgeAhead(way.normalize()) ? 0.6 : 0.16, this.hopPush.z);
        this.getEntityWorld().sendEntityStatus(this, HOP_STATUS);
    }

    // a step up of about a block, with room on top
    private boolean isLedgeAhead(Vec3d way) {
        World world = this.getEntityWorld();
        BlockPos ahead = BlockPos.ofFloored(this.getEntityPos().add(way.multiply(0.6)).add(0.0, 0.5, 0.0));
        VoxelShape shape = world.getBlockState(ahead).getCollisionShape(world, ahead);
        if (shape.isEmpty() || !world.getBlockState(ahead.up()).getCollisionShape(world, ahead.up()).isEmpty()) return false;
        double rise = ahead.getY() + shape.getMax(Direction.Axis.Y) - this.getY();
        return rise > this.getStepHeight() && rise < 1.1;
    }

    // it only hops on the ground, so anything that steers it takes off instead of sliding along
    @Override
    public void travel(Vec3d input) {
        if (this.isOnGround() && !this.isTouchingWater() && (input.y != 0.0 || input.z != 0.0)) {
            this.setVelocity(this.getVelocity().x, 0.25, this.getVelocity().z);
        } else if (!this.isOnGround() && !this.hasNoGravity() && this.horizontalCollision) {
            // a block in the way stops it dead, so push on until the hop has cleared it
            this.setVelocity(this.hopPush.x, this.getVelocity().y, this.hopPush.z);
        }
        super.travel(input);
    }

    @Override
    public void handleStatus(byte status) {
        if (status == HOP_STATUS) this.hopState.start(this.age);
        else super.handleStatus(status);
    }

    @Override
    protected boolean spreadsWings() {
        return super.spreadsWings() && !this.hopState.isRunning();
    }

    @Override
    public void tick() {
        super.tick();
        if (this.isOnGround()) this.hopPush = Vec3d.ZERO;
        // gravity is off while it flies along a path, so taking off cuts a hop short
        if (this.hasNoGravity() || this.hopState.getTimeInMilliseconds(this.age) >= HOP_TICKS * 50) this.hopState.stop();
    }

    @Override
    public float getSoundPitch() {
        return super.getSoundPitch() * 0.6F;
    }
}
