package net.sevenstars.middleearth.features.watchstone;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.ActionResult;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationPropertyHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldEvents;
import net.minecraft.world.WorldView;
import net.minecraft.world.explosion.Explosion;
import net.minecraft.world.tick.ScheduledTickView;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.block.utils.BlockUtilsME;
import org.jetbrains.annotations.Nullable;

import java.util.function.BiConsumer;
import java.util.function.Predicate;
import java.util.stream.Stream;

// The statue, two blocks high. What it holds is in the block entity of the lower half
public class WatchStoneBlock extends BlockWithEntity {
    public static final MapCodec<WatchStoneBlock> CODEC = createCodec(WatchStoneBlock::new);
    public static final EnumProperty<WatchStonePhase> PHASE = EnumProperty.of("phase", WatchStonePhase.class);
    public static final EnumProperty<DoubleBlockHalf> HALF = Properties.DOUBLE_BLOCK_HALF;
    public static final IntProperty ROTATION = Properties.ROTATION;

    private static final VoxelShape FIGURE = Block.createCuboidShape(3, 0, 3, 13, 16, 13);
    private static final VoxelShape KNEELING_TOP = Block.createCuboidShape(3, 0, 3, 13, 7, 13);
    // Without the neighbour updates in which the one half takes the other along
    private static final int SET_HALF = Block.NOTIFY_ALL | Block.FORCE_STATE;
    // Nor the one in which the block entity lets go of the hearts and the weapon
    private static final int CLEAR_HALF = SET_HALF | Block.SKIP_BLOCK_ENTITY_REPLACED_CALLBACK;
    private static final int NEW_POST_RANGE = 4;
    // When there is none close by, or the hearts would stay in a stone that can't become a statue
    private static final int LAST_RESORT_RANGE = 12;
    private static final TagKey<Block> CARVABLE = TagKey.of(RegistryKeys.BLOCK, MiddleEarth.id("watch_stone_carvable"));

    public WatchStoneBlock(Settings settings) {
        super(settings);
        setDefaultState(getDefaultState().with(PHASE, WatchStonePhase.BOULDER).with(HALF, DoubleBlockHalf.LOWER).with(ROTATION, 0));
    }

    @Override
    protected MapCodec<WatchStoneBlock> getCodec() {
        return CODEC;
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(PHASE, HALF, ROTATION);
    }

    static BlockPos lower(BlockState state, BlockPos pos) {
        return state.get(HALF) == DoubleBlockHalf.LOWER ? pos : pos.down();
    }

    @Nullable
    static WatchStoneBlockEntity statueAt(BlockView world, BlockPos pos) {
        BlockState state = world.getBlockState(pos);
        return state.getBlock() instanceof WatchStoneBlock && world.getBlockEntity(lower(state, pos)) instanceof WatchStoneBlockEntity statue ? statue : null;
    }

    static WatchStoneBlockEntity set(World world, BlockPos pos, WatchStonePhase phase, float yaw) {
        BlockState state = WatchStone.BLOCK.getDefaultState().with(PHASE, phase).with(ROTATION, RotationPropertyHelper.fromYaw(yaw));
        world.setBlockState(pos, state, SET_HALF);
        world.setBlockState(pos.up(), state.with(HALF, DoubleBlockHalf.UPPER), SET_HALF);
        return (WatchStoneBlockEntity)world.getBlockEntity(pos);
    }

    static void remove(World world, BlockPos pos) {
        clear(world, pos, SET_HALF);
    }

    // When the creature takes along what the statue holds
    static void leaveEmpty(World world, BlockPos pos) {
        clear(world, pos, CLEAR_HALF);
    }

    private static void clear(World world, BlockPos pos, int flags) {
        world.setBlockState(pos.up(), Blocks.AIR.getDefaultState(), flags);
        world.setBlockState(pos, Blocks.AIR.getDefaultState(), flags);
    }

    static float getYaw(BlockState state) {
        return RotationPropertyHelper.toDegrees(state.get(ROTATION));
    }

    static boolean hasRoom(World world, BlockPos pos) {
        return !world.isOutOfHeightLimit(pos) && !world.isOutOfHeightLimit(pos.up()) && world.getBlockState(pos).isReplaceable() && world.getBlockState(pos.up()).isReplaceable();
    }

    // There, or else on a floor close to it
    @Nullable
    static BlockPos findRoom(World world, BlockPos post, Predicate<BlockPos> isFree) {
        if(isFree.test(post))
            return post;
        Predicate<BlockPos> isFreeFloor = pos -> isFree.test(pos) && world.getBlockState(pos.down()).isSideSolidFullSquare(world, pos.down(), Direction.UP);
        return BlockPos.findClosest(post, NEW_POST_RANGE, NEW_POST_RANGE, isFreeFloor)
                .or(() -> BlockPos.findClosest(post, LAST_RESORT_RANGE, LAST_RESORT_RANGE, isFreeFloor))
                .map(BlockPos::toImmutable).orElse(null);
    }

    static boolean isOccupied(World world, BlockPos pos, Entity except) {
        return !world.getOtherEntities(except, new Box(pos).stretch(0, 1, 0), entity -> entity instanceof LivingEntity && !entity.isSpectator()).isEmpty();
    }

    @Nullable
    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return state.get(HALF) == DoubleBlockHalf.LOWER ? new WatchStoneBlockEntity(pos, state) : null;
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
        return validateTicker(type, WatchStone.BLOCK_ENTITY, (tickedWorld, pos, tickedState, statue) -> statue.tick());
    }

    @Override
    protected BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.INVISIBLE;
    }

    @Override
    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        WatchStonePhase phase = state.get(PHASE);
        if(phase == WatchStonePhase.BOULDER)
            return VoxelShapes.fullCube();
        if(state.get(HALF) == DoubleBlockHalf.LOWER)
            return phase == WatchStonePhase.SHAPED ? VoxelShapes.fullCube() : FIGURE;
        return phase == WatchStonePhase.BROKEN ? KNEELING_TOP : FIGURE;
    }

    @Override
    protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
        Direction otherHalf = state.get(HALF) == DoubleBlockHalf.LOWER ? Direction.UP : Direction.DOWN;
        if(direction == otherHalf && !neighborState.isOf(this))
            return Blocks.AIR.getDefaultState();
        return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
    }

    @Override
    protected BlockState rotate(BlockState state, BlockRotation rotation) {
        return state.with(ROTATION, rotation.rotate(state.get(ROTATION), RotationPropertyHelper.getMax() + 1));
    }

    @Override
    protected BlockState mirror(BlockState state, BlockMirror mirror) {
        return state.with(ROTATION, mirror.mirror(state.get(ROTATION), RotationPropertyHelper.getMax() + 1));
    }

    // Carving starts on two ordinary blocks

    static ActionResult startCarving(PlayerEntity player, World world, BlockPos clicked) {
        BlockPos bottom = findStandingStone(world, clicked);
        if(bottom == null)
            return ActionResult.PASS;
        if(!(player instanceof ServerPlayerEntity serverPlayer))
            return ActionResult.SUCCESS;
        // Three days of work, and then it could never be given hearts
        if(world.getDimension().hasFixedTime()) {
            WatchStone.tell(serverPlayer, "never_night");
            return ActionResult.FAIL;
        }

        BlockState stone = world.getBlockState(bottom);
        if(!BlockUtilsME.canBreak(serverPlayer, bottom, stone, null) || !BlockUtilsME.canBreak(serverPlayer, bottom.up(), stone, null))
            return ActionResult.FAIL;
        WatchStoneBlockEntity statue = set(world, bottom, WatchStonePhase.BOULDER, player.getYaw() + 180);
        statue.setStone(stone.getBlock().getDefaultState());
        statue.useChisel(serverPlayer, player.getMainHandStack());
        return ActionResult.SUCCESS;
    }

    @Nullable
    private static BlockPos findStandingStone(World world, BlockPos clicked) {
        if(!world.getBlockState(clicked).isIn(CARVABLE))
            return null;
        return Stream.of(clicked, clicked.down()).filter(bottom -> isStandingStone(world, bottom)).findFirst().orElse(null);
    }

    // On its own, so that a chisel does nothing to a cliff or a wall
    private static boolean isStandingStone(World world, BlockPos bottom) {
        return world.getBlockState(bottom).isOf(world.getBlockState(bottom.up()).getBlock())
                && hasOpenSides(world, bottom) && hasOpenSides(world, bottom.up()) && isOpen(world, bottom.up(2));
    }

    private static boolean hasOpenSides(World world, BlockPos pos) {
        return Direction.Type.HORIZONTAL.stream().allMatch(side -> isOpen(world, pos.offset(side)));
    }

    private static boolean isOpen(World world, BlockPos pos) {
        return world.getBlockState(pos).getCollisionShape(world, pos).isEmpty();
    }

    // Breaking

    @Override
    protected float calcBlockBreakingDelta(BlockState state, PlayerEntity player, BlockView world, BlockPos pos) {
        // The hearts have to be taken out first
        return state.get(PHASE).hasHearts() ? 0 : super.calcBlockBreakingDelta(state, player, world, pos);
    }

    @Override
    protected void onBlockBreakStart(BlockState state, World world, BlockPos pos, PlayerEntity player) {
        if(player instanceof ServerPlayerEntity)
            provoke(world, pos, player, true);
    }

    private static void provoke(World world, BlockPos pos, @Nullable LivingEntity attacker, boolean close) {
        WatchStoneBlockEntity statue = statueAt(world, pos);
        if(statue != null && attacker != null)
            statue.turnOn(attacker, close);
    }

    @Override
    public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
        BlockState broken = super.onBreak(world, pos, state, player);
        if(world.isClient())
            return broken;
        if(!player.isCreative() && player.canHarvest(state))
            dropStone(world, pos);
        world.setBlockState(state.get(HALF) == DoubleBlockHalf.LOWER ? pos.up() : pos.down(), Blocks.AIR.getDefaultState(), SET_HALF);
        return broken;
    }

    @Override
    protected void onExploded(BlockState state, ServerWorld world, BlockPos pos, Explosion explosion, BiConsumer<ItemStack, BlockPos> stackMerger) {
        if(state.get(PHASE).hasHearts())
            provoke(world, pos, explosion.getCausingEntity(), false);
        else if(explosion.getDestructionType() == Explosion.DestructionType.DESTROY || explosion.getDestructionType() == Explosion.DestructionType.DESTROY_WITH_DECAY) {
            dropStone(world, pos);
            remove(world, lower(state, pos));
        }
    }

    private static void dropStone(World world, BlockPos pos) {
        WatchStoneBlockEntity statue = statueAt(world, pos);
        if(statue != null)
            dropStack(world, pos, new ItemStack(statue.getStone().getBlock(), 2));
    }

    @Override
    protected void spawnBreakParticles(World world, PlayerEntity player, BlockPos pos, BlockState state) {
        WatchStoneBlockEntity statue = statueAt(world, pos);
        world.syncWorldEvent(player, WorldEvents.BLOCK_BROKEN, pos, getRawIdFromState(statue == null ? state : statue.getStone()));
    }

    @Override
    protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
        WatchStoneBlockEntity statue = statueAt(world, pos);
        return statue == null ? ItemStack.EMPTY : new ItemStack(statue.getStone().getBlock());
    }
}
