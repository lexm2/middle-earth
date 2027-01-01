package net.sevenstars.of_beasts_and_wild_things.entity.bird;

import net.minecraft.block.BlockState;
import net.minecraft.entity.EntityData;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.Flutterer;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.control.FlightMoveControl;
import net.minecraft.entity.ai.goal.EscapeDangerGoal;
import net.minecraft.entity.ai.goal.SwimGoal;
import net.minecraft.entity.ai.pathing.BirdNavigation;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.ai.pathing.PathNodeNavigator;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.InterpolatedFlipFlop;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.ChunkRegion;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.chunk.ProtoChunk;
import org.jetbrains.annotations.Nullable;

// Wild birds that walk, and take wing when a player or predator comes close: raven, thrush and heron
public abstract class FlyingBirdEntity extends BirdEntity implements Flutterer {
    private static final int CAP = 4, CAP_RANGE = 48;
    // times the flying speed attribute gives the push per tick: about 9 blocks a second at 0.4, vanilla's is a fifth of it
    private static final float THRUST = 0.1F;
    private static final float BRAKING_NODES = 6.0F;

    // client only: 0 folded .. 1 spread
    public final InterpolatedFlipFlop wings = new InterpolatedFlipFlop(4);

    protected FlyingBirdEntity(EntityType<? extends AnimalEntity> type, World world) {
        super(type, world);
        this.moveControl = new FlightMoveControl(this, 10, false);
        this.setPathfindingPenalty(PathNodeType.DANGER_FIRE, -1.0F);
        this.setPathfindingPenalty(PathNodeType.DAMAGE_FIRE, -1.0F);
    }

    // each kind counts only its own against the cap
    public static <T extends FlyingBirdEntity> boolean canSpawn(EntityType<T> type, WorldAccess world, SpawnReason reason, BlockPos pos, Random random) {
        return MobEntity.canMobSpawn(type, world, reason, pos, random) && isLightLevelValidForNaturalSpawn(world, pos) && countNearby(type, world, pos) < CAP;
    }

    private static long countNearby(EntityType<?> type, WorldAccess world, BlockPos pos) {
        if (!(world instanceof ChunkRegion)) return world.getEntitiesByType(type, new Box(pos).expand(CAP_RANGE), bird -> true).size();
        // while a chunk generates its entities are only saved data, and other threads may be filling the neighbours' lists
        if (!(world.getChunk(pos) instanceof ProtoChunk chunk)) return 0;
        String id = EntityType.getId(type).toString();
        return chunk.getEntities().stream().filter(entity -> id.equals(entity.getString("id", ""))).count();
    }

    // where to aim to fly to a spot at this height: more than they would climb on foot, so they take off even when it isn't open air there
    int flightY(double targetY) {
        return Math.max(MathHelper.floor(targetY), this.getBlockY()) + WalkingBirdPathNodeMaker.FLIGHT_HEIGHT;
    }

    // vanilla mobs ignore players on Peaceful
    @Override
    public boolean canTarget(LivingEntity target) {
        return target.canTakeDamage();
    }

    // takes priorities 0 to 2
    protected void addEscapeGoals(double panicSpeed, float fleeDistance, double slowSpeed, double fastSpeed) {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new EscapeDangerGoal(this, panicSpeed) {
            @Override
            protected boolean findTarget() {
                if (!super.findTarget()) return false;
                this.targetY = flightY(this.targetY);
                return true;
            }
        });
        this.goalSelector.add(2, new FlyAwayGoal(this, fleeDistance, slowSpeed, fastSpeed));
    }

    @Override
    protected EntityNavigation createNavigation(World world) {
        return new BirdNavigation(this, world) {
            // vanilla wants the spot itself to be solid, so fleeing and strolling never found anywhere to go
            @Override
            public boolean isValidPosition(BlockPos pos) {
                return super.isValidPosition(pos.down());
            }

            // vanilla may stop a block short, which leaves a bird hovering beside its perch
            @Override
            public boolean startMovingTo(double x, double y, double z, double speed) {
                return this.startMovingTo(x, y, z, 0, speed);
            }

            @Override
            protected PathNodeNavigator createPathNodeNavigator(int range) {
                this.nodeMaker = new WalkingBirdPathNodeMaker();
                return new PathNodeNavigator(this.nodeMaker, range);
            }
        };
    }

    // eases off toward the end of the path, or they shoot past it and circle back; 0.3 stays above vanilla's push
    @Override
    protected float getOffGroundSpeed() {
        Path path = this.navigation.getCurrentPath();
        if (path == null) return super.getOffGroundSpeed();
        return THRUST * Math.clamp((path.getLength() - path.getCurrentNodeIndex()) / BRAKING_NODES, 0.3F, 1.0F);
    }

    @Override
    public boolean isInAir() {
        return !this.isOnGround() && !this.isTouchingWater();
    }

    protected boolean spreadsWings() {
        return this.isInAir();
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getEntityWorld().isClient()) this.wings.tick(this.spreadsWings());
    }

    @Override
    protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) {
    }

    @Override
    public boolean isBreedingItem(ItemStack stack) {
        return false;
    }

    @Nullable
    @Override
    public PassiveEntity createChild(ServerWorld world, PassiveEntity mate) {
        return null;
    }

    @Override
    public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason reason, @Nullable EntityData data) {
        // there are no chicks, so none in a flock either
        return super.initialize(world, difficulty, reason, data == null ? new PassiveData(false) : data);
    }

    // the parrot's voice until they get their own, each bird at its own pitch
    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.ENTITY_PARROT_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_PARROT_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_PARROT_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(SoundEvents.ENTITY_PARROT_STEP, 0.15F, 0.8F);
    }
}
