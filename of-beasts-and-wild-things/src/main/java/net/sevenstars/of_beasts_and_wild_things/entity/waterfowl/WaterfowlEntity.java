package net.sevenstars.of_beasts_and_wild_things.entity.waterfowl;

import net.minecraft.entity.AnimationState;
import net.minecraft.entity.EntityStatuses;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.goal.AnimalMateGoal;
import net.minecraft.entity.ai.goal.FollowParentGoal;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.TemptGoal;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Util;
import net.minecraft.util.InterpolatedFlipFlop;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.event.GameEvent;
import net.sevenstars.of_beasts_and_wild_things.entity.bird.FloatingBirdEntity;
import net.sevenstars.of_beasts_and_wild_things.entity.bird.WanderToWaterGoal;
import net.sevenstars.of_beasts_and_wild_things.utils.BiomeTagsWT;
import org.jetbrains.annotations.Nullable;

import java.util.List;

// Ducks and geese: they paddle about, dabble, preen and lay eggs like chickens
public abstract class WaterfowlEntity extends FloatingBirdEntity {
    // the longest idle clip, 4 seconds
    private static final int IDLE_CLIP_TICKS = 80;
    // between two bites
    static final int ATTACK_TICKS = 20;

    // client only
    final AnimationState eatState = new AnimationState(), dabbleState = new AnimationState(), preenState = new AnimationState(),
            ruffleState = new AnimationState(), attackState = new AnimationState();
    final InterpolatedFlipFlop afloat = new InterpolatedFlipFlop(5), calm = new InterpolatedFlipFlop(4), looking = new InterpolatedFlipFlop(6);
    private int idleTimer = 100 + this.random.nextInt(200);
    private int idleClipTicks;

    private int eggLayTime = nextEggLayTime();

    protected WaterfowlEntity(EntityType<? extends AnimalEntity> type, World world) {
        super(type, world);
    }

    protected abstract List<WaterfowlVariant> variants();

    protected abstract Item egg();

    // share of the body under water
    protected abstract double draught();

    protected boolean laysEggs() {
        return true;
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(3, new AnimalMateGoal(this, 1.0));
        this.goalSelector.add(4, new TemptGoal(this, 1.0, this::isBreedingItem, false));
        this.goalSelector.add(5, new FollowParentGoal(this, 1.1));
        this.goalSelector.add(6, new WanderToWaterGoal(this, 1.0, 120));
        WanderAroundFarGoal stroll = new WanderAroundFarGoal(this, 1.0);
        stroll.setChance(300);
        this.goalSelector.add(7, stroll);
        this.goalSelector.add(8, new LookAtEntityGoal(this, PlayerEntity.class, 6.0F));
        this.goalSelector.add(9, new LookAroundGoal(this));
    }

    public static boolean canSpawn(EntityType<? extends AnimalEntity> type, WorldAccess world, SpawnReason reason, BlockPos pos, Random random) {
        return isShore(world, pos) && isLightLevelValidForNaturalSpawn(world, pos);
    }

    @Override
    protected void updateFloating() {
        if (!this.isTouchingWater()) return;
        boolean under = this.getEntityWorld().getFluidState(this.getBlockPos().up()).isIn(FluidTags.WATER);
        double offLine = this.getFluidHeight(FluidTags.WATER) - this.getHeight() * this.draught();
        Vec3d velocity = this.getVelocity();
        this.setVelocity(velocity.x, under ? 0.1 : Math.clamp(offLine * 0.4, -0.05, 0.1), velocity.z);
        if (!under) this.setOnGround(true);
    }

    public WaterfowlVariant getVariant() {
        List<WaterfowlVariant> variants = variants();
        return variants.get(variantId() % variants.size());
    }

    @Override
    protected int pickVariant(ServerWorldAccess world) {
        boolean farm = world.getBiome(this.getBlockPos()).isIn(BiomeTagsWT.SPAWNS_FARM_FOWL);
        List<WaterfowlVariant> kinds = variants().stream().filter(variant -> variant.farm == farm).toList();
        return variants().indexOf(Util.getRandom(kinds, this.random));
    }

    @Override
    public void writeCustomData(WriteView view) {
        super.writeCustomData(view);
        view.putInt("EggLayTime", eggLayTime);
    }

    @Override
    public void readCustomData(ReadView view) {
        super.readCustomData(view);
        eggLayTime = view.getInt("EggLayTime", eggLayTime);
    }

    @Override
    public boolean isBreedingItem(ItemStack stack) {
        return stack.isIn(ItemTags.CHICKEN_FOOD);
    }

    @Nullable
    @Override
    public PassiveEntity createChild(ServerWorld world, PassiveEntity mate) {
        if (!(this.getType().create(world, SpawnReason.BREEDING) instanceof WaterfowlEntity child)) return null;
        child.setVariantId((this.random.nextBoolean() ? this : (WaterfowlEntity) mate).variantId());
        return child;
    }

    @Override
    public void tickMovement() {
        super.tickMovement();
        if (this.getEntityWorld() instanceof ServerWorld world && this.isAlive() && !this.isBaby()
                && laysEggs() && --eggLayTime <= 0) {
            this.playSound(SoundEvents.ENTITY_CHICKEN_EGG);
            this.dropItem(world, egg());
            this.emitGameEvent(GameEvent.ENTITY_PLACE);
            eggLayTime = nextEggLayTime();
        }
        if (this.getEntityWorld().isClient()) animate();
    }

    // 5 to 10 minutes, like a chicken
    private int nextEggLayTime() {
        return 6000 + this.random.nextInt(6000);
    }

    private void animate() {
        if (attackState.getTimeInMilliseconds(this.age) >= ATTACK_TICKS * 50) attackState.stop();
        boolean still = this.limbAnimator.getSpeed() < 0.05F && !attackState.isRunning();
        afloat.tick(this.isTouchingWater());
        calm.tick(still);
        if (calm.getValue(1.0F) == 0.0F) {
            eatState.stop();
            dabbleState.stop();
            preenState.stop();
            ruffleState.stop();
            idleClipTicks = 0;
        } else if (still && --idleTimer <= 0) {
            idleClipTicks = IDLE_CLIP_TICKS;
            idleTimer = 120 + this.random.nextInt(240);
            AnimationState clip = this.isTouchingWater() ? dabbleState : switch (this.random.nextInt(4)) {
                case 0, 1 -> eatState;
                case 2 -> preenState;
                default -> ruffleState;
            };
            clip.start(this.age);
        }
        looking.tick(--idleClipTicks <= 0 && !attackState.isRunning());
    }

    @Override
    public void handleStatus(byte status) {
        if (status == EntityStatuses.PLAY_ATTACK_SOUND) attackState.start(this.age);
        else super.handleStatus(status);
    }
}
