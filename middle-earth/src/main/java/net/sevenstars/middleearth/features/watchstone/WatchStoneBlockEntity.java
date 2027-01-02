package net.sevenstars.middleearth.features.watchstone;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.AnimationState;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.ItemScatterer;
import net.minecraft.util.Uuids;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.GlobalPos;
import net.sevenstars.middleearth.item.DataComponentTypesME;
import net.sevenstars.middleearth.utils.ItemTagsME;
import net.sevenstars.middleearth.utils.item.DamageableItemUtils;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

// The statue at its post: carving, the hearts it is given, and the watch it keeps
public class WatchStoneBlockEntity extends BlockEntity {
    // Taller than an elf and it no longer fits through doors
    private static final float MAX_SCALE = 1.06f;
    private static final int CARVING_TICKS = 200;
    private static final int STROKE_TICKS = 6;
    private static final int MENDING_STONES = 8;
    // Whole again after a day
    private static final int HEAL_TICKS = 240;
    private static final int EYES_OPEN_TICKS = 40;
    // The client repeats a held use every 4 ticks, and some come late
    private static final int HELD_TICKS = 7;
    private static final int EYES_OPEN = 0;
    private static final int RISE = 1;

    private BlockState stone = Blocks.BLACKSTONE.getDefaultState();
    private StatuePose pose = StatuePose.FOLDED;
    private ItemStack weapon = ItemStack.EMPTY;
    private float scale = 1;
    private float health = WatchStoneEntity.MAX_HEALTH;
    @Nullable
    private UUID owner;
    // The creature carries the same one. Only while there is an owner
    @Nullable
    private UUID bond;
    // From a name tag on the creature
    @Nullable
    private Text customName;
    // World time, so that it also heals while no one is near
    private long healedAt;

    private int carved;
    private long carvedOnDay = -1;
    private int lastStroke;
    private final Map<UUID, Integer> lastTouches = new HashMap<>();
    @Nullable
    private HomeWatch watch;

    private int age;
    // Only on the client
    public final AnimationState rising = new AnimationState();
    private int eyesOpenUntil;

    public WatchStoneBlockEntity(BlockPos pos, BlockState state) {
        super(WatchStone.BLOCK_ENTITY, pos, state);
    }

    public WatchStonePhase getPhase() {
        return getCachedState().get(WatchStoneBlock.PHASE);
    }

    private void setPhase(WatchStonePhase phase, float yaw) {
        WatchStoneBlock.set(world, pos, phase, yaw);
        sync();
    }

    private void setPhase(WatchStonePhase phase) {
        setPhase(phase, getYaw());
    }

    private void sync() {
        markDirty();
        world.updateListeners(pos, getCachedState(), getCachedState(), Block.NOTIFY_LISTENERS);
    }

    public BlockState getStone() {
        return stone;
    }

    public StatuePose getPose() {
        return pose;
    }

    public ItemStack getWeapon() {
        return weapon;
    }

    public float getScale() {
        return scale;
    }

    public float getYaw() {
        return WatchStoneBlock.getYaw(getCachedState());
    }

    public float getHealth() {
        return health;
    }

    public int getAge() {
        return age;
    }

    public boolean hasOpenEyes() {
        return age < eyesOpenUntil;
    }

    @Nullable
    UUID getOwner() {
        return owner;
    }

    @Nullable
    UUID getBond() {
        return bond;
    }

    private void setOwner(@Nullable UUID owner, @Nullable UUID bond) {
        this.owner = owner;
        this.bond = bond;
        watch = null;
    }

    @Nullable
    Text getCustomName() {
        return customName;
    }

    HomeWatch getWatch() {
        if(watch == null)
            watch = new HomeWatch((ServerWorld)world, pos, owner);
        return watch;
    }

    void setStone(BlockState stone) {
        this.stone = stone;
        sync();
    }

    void tick() {
        age++;
        if(!(world instanceof ServerWorld serverWorld) || !getPhase().hasHearts())
            return;
        if(age % 20 == 0 && !isBoundHere())
            returnHearts();
        else if(getPhase() == WatchStonePhase.ASLEEP)
            keepWatch(serverWorld);
    }

    // Not if the bond was released while this chunk was not loaded, and a clone of a statue holds nothing
    private boolean isBoundHere() {
        return owner != null && BondEffects.of(world.getServer(), owner).isBoundTo(bond, globalPos());
    }

    private GlobalPos globalPos() {
        return GlobalPos.create(world.getRegistryKey(), pos);
    }

    private void keepWatch(ServerWorld world) {
        long healed = (world.getTime() - healedAt) / HEAL_TICKS;
        if(healed > 0) {
            healedAt += healed * HEAL_TICKS;
            if(health < WatchStoneEntity.MAX_HEALTH) {
                health = Math.min(health + healed, WatchStoneEntity.MAX_HEALTH);
                sync();
            }
        }
        if(age % 20 != 0)
            return;
        BondEffects.of(world.getServer(), owner).seenSinceStart = true;
        getWatch().forgetOld();
        if(getWatch().isThreatened() || age % 40 == 0 && getWatch().findFire(pos.toCenterPos()) != null)
            wake();
    }

    void turnOn(LivingEntity attacker, boolean close) {
        if(getPhase() == WatchStonePhase.ASLEEP && isBoundHere() && getWatch().holdAgainst(attacker, close))
            wake();
    }

    private void wake() {
        // Still there if it only just came back, or if the game crashed after a fight
        if(world.getEntity(bond) instanceof WatchStoneEntity leftover)
            leftover.vanish();
        WatchStoneEntity creature = WatchStone.ENTITY.create(world, SpawnReason.CONVERSION);
        if(creature == null)
            return;
        creature.leavePost(this);
        if(!world.spawnEntity(creature))
            return;
        WatchStoneBlock.leaveEmpty(world, pos);
        creature.playSound(SoundEvents.BLOCK_DEEPSLATE_BREAK, 1.5f, 0.6f);
    }

    // The creature is back
    void takeOver(WatchStoneEntity creature) {
        setOwner(creature.getOwner(), creature.getUuid());
        watch = creature.getWatch();
        stone = creature.getStone();
        pose = creature.getStatuePose();
        weapon = creature.getMainHandStack().copy();
        scale = (float)creature.getAttributeBaseValue(EntityAttributes.SCALE);
        health = creature.getHealth();
        customName = creature.getCustomName();
        healedAt = world.getTime();
        if(owner != null)
            BondEffects.changeStone(world.getServer(), owner, describe());
        sync();
    }

    void putBack(UUID owner, StoneBond.Stone lost) {
        setOwner(owner, lost.id());
        stone = lost.block();
        pose = lost.pose();
        weapon = lost.weapon().copy();
        scale = lost.scale();
        healedAt = world.getTime();
        BondEffects.changeStone(world.getServer(), owner, describe());
        sync();
    }

    // Carving and the ritual

    ActionResult use(PlayerEntity player) {
        ItemStack held = player.getMainHandStack();
        WatchStonePhase phase = getPhase();
        boolean mayChange = !player.isBlockBreakingRestricted(world, pos, player.getGameMode());
        boolean finished = phase == WatchStonePhase.FIGURE || phase == WatchStonePhase.ASLEEP && player.getUuid().equals(owner);
        if(mayChange && held.isIn(ItemTagsME.CHISELS) && (phase != WatchStonePhase.ASLEEP || finished)) {
            if(player instanceof ServerPlayerEntity serverPlayer)
                useChisel(serverPlayer, held);
            return ActionResult.SUCCESS;
        }
        boolean takesWeapon = held.isEmpty() && !player.isSneaking() && !weapon.isEmpty();
        if(mayChange && finished && (takesWeapon || FightingStyle.isWeapon(held))) {
            if(player instanceof ServerPlayerEntity serverPlayer && startsTap(serverPlayer))
                swapWeapon(serverPlayer, held);
            return ActionResult.SUCCESS;
        }
        if(!held.isEmpty() || !player.isSneaking() || phase.isUnfinished())
            return ActionResult.PASS;
        if(player instanceof ServerPlayerEntity serverPlayer)
            HeartRitual.touch(this, serverPlayer, startsTap(serverPlayer));
        return ActionResult.CONSUME;
    }

    void useChisel(ServerPlayerEntity player, ItemStack chisel) {
        boolean isNewTap = startsTap(player);
        if(getPhase() == WatchStonePhase.BROKEN)
            mend(player, chisel);
        else if(getPhase().isUnfinished())
            carve(player, chisel, isNewTap);
        else if(isNewTap)
            changePose(player);
    }

    private void carve(ServerPlayerEntity player, ItemStack chisel, boolean isNewTap) {
        long day = player.getEntityWorld().getDay();
        if(day == carvedOnDay && !player.isCreative()) {
            // Still holding on after the stage was done, and that message should stay
            if(isNewTap)
                WatchStone.tell(player, "rest_until_tomorrow");
            return;
        }
        // The client repeats a held use every 4 ticks
        carved += Math.clamp(age - lastStroke, 1, STROKE_TICKS);
        // Strokes add 4, so about every 10 ticks
        if(age - lastStroke > STROKE_TICKS || carved % 10 < 4)
            chip(6);
        lastStroke = age;
        markDirty();
        if(carved < CARVING_TICKS)
            return;

        carved = 0;
        carvedOnDay = day;
        WatchStonePhase next = getPhase().carveNext();
        if(next == WatchStonePhase.BODY)
            scale = Math.min(player.getScale(), MAX_SCALE);
        setPhase(next, player.getYaw() + 180);
        chip(40);
        wear(player, chisel);
        WatchStone.tell(player, next == WatchStonePhase.FIGURE ? "finished" : "stage_done");
    }

    private void changePose(ServerPlayerEntity player) {
        pose = pose.next(weapon);
        rememberLook();
        chip(20);
        WatchStone.tell(player, "pose." + pose.asString());
    }

    private void swapWeapon(ServerPlayerEntity player, ItemStack held) {
        ItemStack old = weapon;
        weapon = held.splitUnlessCreative(1, player);
        // Given while sneaking, a dagger would stay raised to strike
        weapon.remove(DataComponentTypesME.SNEAK_ATTACK_DATA);
        pose = pose.fitting(weapon);
        rememberLook();
        if(player.getMainHandStack().isEmpty())
            player.setStackInHand(Hand.MAIN_HAND, old);
        else
            player.getInventory().offerOrDrop(old);
        play(SoundEvents.ITEM_ARMOR_EQUIP_GENERIC.value(), 1, 0.8f);
    }

    // False while the button is held, so that there is one change for each tap
    private boolean startsTap(ServerPlayerEntity player) {
        Integer last = lastTouches.put(player.getUuid(), age);
        return last == null || age - last > HELD_TICKS;
    }

    private void rememberLook() {
        if(isBoundHere())
            BondEffects.changeStone(world.getServer(), owner, describe());
        sync();
    }

    private StoneBond.Stone describe() {
        return new StoneBond.Stone(bond, globalPos(), stone, pose, weapon.copy(), scale, getYaw());
    }

    private static void wear(ServerPlayerEntity player, ItemStack chisel) {
        if(player.isCreative() || !DamageableItemUtils.wearOut(chisel))
            return;
        player.sendEquipmentBreakStatus(chisel.getItem(), EquipmentSlot.MAINHAND);
        chisel.decrement(1);
    }

    private void chip(int particles) {
        ((ServerWorld)world).spawnParticles(new BlockStateParticleEffect(ParticleTypes.BLOCK, stone),
                pos.getX() + 0.5, pos.getY() + 1.1, pos.getZ() + 0.5, particles, 0.3, 0.4, 0.3, 0.05);
        play(stone.getSoundGroup().getHitSound(), 1, 0.9f + world.random.nextFloat() * 0.2f);
    }

    private void play(SoundEvent sound, float volume, float pitch) {
        world.playSound(null, pos, sound, SoundCategory.BLOCKS, volume, pitch);
    }

    private void mend(ServerPlayerEntity player, ItemStack chisel) {
        Item item = stone.getBlock().asItem();
        if(!player.isCreative()) {
            if(player.getInventory().count(item) < MENDING_STONES) {
                player.sendMessage(WatchStone.message("needs_stone", MENDING_STONES, item.getName()), true);
                return;
            }
            player.getInventory().remove(stack -> stack.isOf(item), MENDING_STONES, player.playerScreenHandler.getCraftingInput());
        }
        wear(player, chisel);
        healedAt = world.getTime();
        setPhase(WatchStonePhase.ASLEEP);
        world.addSyncedBlockEvent(pos, getCachedState().getBlock(), RISE, 0);
        chip(40);
    }

    void receiveHearts(ServerPlayerEntity player) {
        setOwner(player.getUuid(), UUID.randomUUID());
        health = WatchStoneEntity.MAX_HEALTH;
        healedAt = world.getTime();
        BondEffects.bind(player, describe());
        setPhase(WatchStonePhase.ASLEEP);
        world.addSyncedBlockEvent(pos, getCachedState().getBlock(), EYES_OPEN, 0);
        play(SoundEvents.ENTITY_WARDEN_HEARTBEAT, 2, 0.7f);
        player.swingHand(player.getActiveHand(), true);
    }

    void returnHearts() {
        forgetOwner();
        if(getPhase() == WatchStonePhase.BROKEN) {
            chip(80);
            play(stone.getSoundGroup().getBreakSound(), 1, 0.8f);
            WatchStoneBlock.remove(world, pos);
            return;
        }
        setPhase(WatchStonePhase.FIGURE);
        play(SoundEvents.ENTITY_WARDEN_HEARTBEAT, 1, 1);
    }

    private void forgetOwner() {
        if(isBoundHere())
            BondEffects.release(world.getServer(), owner);
        setOwner(null, null);
    }

    @Override
    public void onBlockReplaced(BlockPos pos, BlockState oldState) {
        super.onBlockReplaced(pos, oldState);
        if(world instanceof ServerWorld) {
            forgetOwner();
            ItemScatterer.spawn(world, pos.getX(), pos.getY(), pos.getZ(), weapon);
        }
    }

    @Override
    public boolean onSyncedBlockEvent(int type, int data) {
        if(world.isClient()) {
            if(type == RISE)
                rising.start(age);
            else
                eyesOpenUntil = age + EYES_OPEN_TICKS;
        }
        return true;
    }

    // Saving

    @Override
    protected void writeData(WriteView view) {
        super.writeData(view);
        view.put("stone", BlockState.CODEC, stone);
        view.put("pose", StatuePose.CODEC, pose);
        view.put("weapon", ItemStack.OPTIONAL_CODEC, weapon);
        view.putFloat("scale", scale);
        view.putFloat("health", health);
        view.putNullable("owner", Uuids.INT_STREAM_CODEC, owner);
        view.putNullable("bond", Uuids.INT_STREAM_CODEC, bond);
        view.putNullable("custom_name", TextCodecs.CODEC, customName);
        view.putLong("healed_at", healedAt);
        view.putInt("carved", carved);
        view.putLong("carved_on_day", carvedOnDay);
    }

    @Override
    protected void readData(ReadView view) {
        super.readData(view);
        stone = view.read("stone", BlockState.CODEC).orElse(Blocks.BLACKSTONE.getDefaultState());
        pose = view.read("pose", StatuePose.CODEC).orElse(StatuePose.FOLDED);
        weapon = view.read("weapon", ItemStack.OPTIONAL_CODEC).orElse(ItemStack.EMPTY);
        pose = pose.fitting(weapon);
        scale = view.getFloat("scale", 1);
        health = view.getFloat("health", WatchStoneEntity.MAX_HEALTH);
        setOwner(view.read("owner", Uuids.INT_STREAM_CODEC).orElse(null), view.read("bond", Uuids.INT_STREAM_CODEC).orElse(null));
        customName = view.read("custom_name", TextCodecs.CODEC).orElse(null);
        healedAt = view.getLong("healed_at", 0);
        carved = view.getInt("carved", 0);
        carvedOnDay = view.getLong("carved_on_day", -1);
    }

    @Override
    public Packet<ClientPlayPacketListener> toUpdatePacket() {
        return BlockEntityUpdateS2CPacket.create(this);
    }

    @Override
    public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) {
        return createNbt(registries);
    }
}
