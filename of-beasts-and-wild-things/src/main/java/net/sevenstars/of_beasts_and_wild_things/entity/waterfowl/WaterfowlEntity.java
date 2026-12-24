package net.sevenstars.of_beasts_and_wild_things.entity.waterfowl;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.AnimationState;
import net.minecraft.entity.EntityData;
import net.minecraft.entity.EntityStatuses;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.goal.AnimalMateGoal;
import net.minecraft.entity.ai.goal.FollowParentGoal;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.TemptGoal;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LocalDifficulty;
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
    private static final TrackedData<Integer> VARIANT = DataTracker.registerData(WaterfowlEntity.class, TrackedDataHandlerRegistry.INTEGER);
    private static final int ATTACK_TICKS = 20;

    // client only
    final AnimationState swimState = new AnimationState(), idleState = new AnimationState(), attackState = new AnimationState();
    private IdleAction idleAction = IdleAction.EAT;
    private int idleTimer = 100 + this.random.nextInt(200);
    private int idleEnd, attackEnd;

    private int eggLayTime = nextEggLayTime();

    protected WaterfowlEntity(EntityType<? extends AnimalEntity> type, World world) {
        super(type, world);
    }

    protected abstract List<WaterfowlVariant> wildVariants();

    protected abstract WaterfowlVariant farmVariant();

    protected abstract Item egg();

    @Override
    protected void initGoals() {
        this.goalSelector.add(3, new AnimalMateGoal(this, 1.0));
        this.goalSelector.add(4, new TemptGoal(this, 1.0, this::isBreedingItem, false));
        this.goalSelector.add(5, new FollowParentGoal(this, 1.1));
        this.goalSelector.add(6, new WanderToWaterGoal(this, 1.0, 120, false));
        WanderAroundFarGoal stroll = new WanderAroundFarGoal(this, 1.0);
        stroll.setChance(300);
        this.goalSelector.add(7, stroll);
        this.goalSelector.add(8, new LookAtEntityGoal(this, PlayerEntity.class, 6.0F));
        this.goalSelector.add(9, new LookAroundGoal(this));
    }

    // wild birds spawn on the banks too, not just on grass
    public static boolean canSpawn(EntityType<? extends AnimalEntity> type, WorldAccess world, SpawnReason reason, BlockPos pos, Random random) {
        BlockState below = world.getBlockState(pos.down());
        return (below.isIn(BlockTags.DIRT) || below.isIn(BlockTags.SAND) || below.isOf(Blocks.GRAVEL))
                && isLightLevelValidForNaturalSpawn(world, pos);
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(VARIANT, wildVariants().getFirst().ordinal());
    }

    public WaterfowlVariant getVariant() {
        return WaterfowlVariant.byId(this.dataTracker.get(VARIANT));
    }

    private void setVariant(WaterfowlVariant variant) {
        this.dataTracker.set(VARIANT, variant.ordinal());
    }

    @Override
    public void writeCustomData(WriteView view) {
        super.writeCustomData(view);
        view.put("Variant", WaterfowlVariant.CODEC, getVariant());
        view.putInt("EggLayTime", eggLayTime);
    }

    @Override
    public void readCustomData(ReadView view) {
        super.readCustomData(view);
        view.read("Variant", WaterfowlVariant.CODEC).ifPresent(this::setVariant);
        eggLayTime = view.getInt("EggLayTime", eggLayTime);
    }

    @Override
    public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason reason, @Nullable EntityData data) {
        boolean farm = world.getBiome(this.getBlockPos()).isIn(BiomeTagsWT.FARM_FOWL_SPAWNS);
        setVariant(farm ? farmVariant() : Util.getRandom(wildVariants(), this.random));
        return super.initialize(world, difficulty, reason, data);
    }

    @Override
    public boolean isBreedingItem(ItemStack stack) {
        return stack.isIn(ItemTags.CHICKEN_FOOD);
    }

    @Nullable
    @Override
    public PassiveEntity createChild(ServerWorld world, PassiveEntity mate) {
        if (!(this.getType().create(world, SpawnReason.BREEDING) instanceof WaterfowlEntity child)) return null;
        child.setVariant((this.random.nextBoolean() ? this : (WaterfowlEntity) mate).getVariant());
        return child;
    }

    @Override
    public void tickMovement() {
        super.tickMovement();
        if (this.getEntityWorld() instanceof ServerWorld world && this.isAlive() && !this.isBaby() && --eggLayTime <= 0) {
            this.playSound(SoundEvents.ENTITY_CHICKEN_EGG, 1.0F, (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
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
        swimState.setRunning(this.isTouchingWater(), this.age);
        if (this.age >= attackEnd) attackState.stop();
        boolean still = this.limbAnimator.getSpeed() < 0.05F && !attackState.isRunning();
        if (!still || this.age >= idleEnd) idleState.stop();
        if (still && --idleTimer <= 0) {
            idleTimer = 120 + this.random.nextInt(240);
            idleAction = this.isTouchingWater() ? IdleAction.DABBLE : switch (this.random.nextInt(4)) {
                case 0, 1 -> IdleAction.EAT;
                case 2 -> IdleAction.PREEN;
                default -> IdleAction.RUFFLE;
            };
            idleState.start(this.age);
            idleEnd = this.age + idleAction.ticks;
        }
    }

    IdleAction getIdleAction() {
        return idleAction;
    }

    @Override
    public void handleStatus(byte status) {
        if (status == EntityStatuses.PLAY_ATTACK_SOUND) {
            attackState.start(this.age);
            attackEnd = this.age + ATTACK_TICKS;
        } else super.handleStatus(status);
    }

    // lengths of the clips WaterfowlModel plays for them
    enum IdleAction {
        EAT(70),
        DABBLE(40),
        PREEN(75),
        RUFFLE(22);

        private final int ticks;

        IdleAction(int ticks) {
            this.ticks = ticks;
        }
    }
}
