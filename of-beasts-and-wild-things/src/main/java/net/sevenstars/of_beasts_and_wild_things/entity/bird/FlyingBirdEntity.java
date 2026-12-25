package net.sevenstars.of_beasts_and_wild_things.entity.bird;

import net.minecraft.block.BlockState;
import net.minecraft.entity.EntityData;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.Flutterer;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.control.FlightMoveControl;
import net.minecraft.entity.ai.goal.EscapeDangerGoal;
import net.minecraft.entity.ai.goal.FlyGoal;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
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
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import org.jetbrains.annotations.Nullable;

// Wild birds that walk, and take wing when a player comes close: raven, thrush and heron
public abstract class FlyingBirdEntity extends BirdEntity implements Flutterer {
    private static final int CAP = 4, CAP_RANGE = 48;
    // times the flying speed attribute gives the push per tick: about 9 blocks a second at 0.4, vanilla's is a fifth of it
    private static final float THRUST = 0.1F;
    private static final float BRAKING_BLOCKS = 6.0F;

    protected FlyingBirdEntity(EntityType<? extends AnimalEntity> type, World world) {
        super(type, world);
        this.moveControl = new FlightMoveControl(this, 10, false);
        this.setPathfindingPenalty(PathNodeType.DANGER_FIRE, -1.0F);
    }

    // the cap thins out later spawns of each kind; it can't count birds while a chunk generates
    public static <T extends FlyingBirdEntity> boolean canSpawn(EntityType<T> type, WorldAccess world, SpawnReason reason, BlockPos pos, Random random) {
        return MobEntity.canMobSpawn(type, world, reason, pos, random) && isLightLevelValidForNaturalSpawn(world, pos)
                && world.getEntitiesByType(type, new Box(pos).expand(CAP_RANGE), bird -> true).size() < CAP;
    }

    // takes priorities 0 to 2
    protected void addEscapeGoals(double panicSpeed, float fleeDistance, double slowSpeed, double fastSpeed) {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new EscapeDangerGoal(this, panicSpeed) {
            @Override
            protected boolean findTarget() {
                if (!super.findTarget()) return false;
                this.targetY += FlyAwayGoal.HEIGHT;
                return true;
            }
        });
        this.goalSelector.add(2, new FlyAwayGoal(this, fleeDistance, slowSpeed, fastSpeed));
    }

    // takes priorities 4 to 7
    protected void addPerchingGoals(int flyChance, Goal stroll, float lookRange) {
        FlyGoal fly = new FlyGoal(this, 1.0) {
            // raised, or they would walk to a spot on the ground nearby
            @Nullable
            @Override
            protected Vec3d getWanderTarget() {
                Vec3d target = super.getWanderTarget();
                return target == null ? null : target.add(0.0, FlyAwayGoal.HEIGHT, 0.0);
            }
        };
        fly.setChance(flyChance);
        this.goalSelector.add(4, fly);
        this.goalSelector.add(5, stroll);
        this.goalSelector.add(6, new LookAtEntityGoal(this, PlayerEntity.class, lookRange));
        this.goalSelector.add(7, new LookAroundGoal(this));
    }

    @Override
    protected EntityNavigation createNavigation(World world) {
        return new BirdNavigation(this, world) {
            // vanilla wants the spot itself to be solid, so fleeing and strolling never found anywhere to go
            @Override
            public boolean isValidPosition(BlockPos pos) {
                return super.isValidPosition(pos.down());
            }

            @Override
            protected PathNodeNavigator createPathNodeNavigator(int range) {
                this.nodeMaker = new WalkingBirdPathNodeMaker();
                return new PathNodeNavigator(this.nodeMaker, range);
            }
        };
    }

    // eases off toward the end of the path, or they shoot past it and circle back
    @Override
    protected float getOffGroundSpeed() {
        Path path = this.navigation.getCurrentPath();
        if (!this.isInAir() || path == null) return super.getOffGroundSpeed();
        return THRUST * Math.clamp((path.getLength() - path.getCurrentNodeIndex()) / BRAKING_BLOCKS, 0.3F, 1.0F);
    }

    @Override
    public boolean isInAir() {
        return !this.isOnGround() && !this.isTouchingWater();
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
