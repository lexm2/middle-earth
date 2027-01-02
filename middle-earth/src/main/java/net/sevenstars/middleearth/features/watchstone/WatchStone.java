package net.sevenstars.middleearth.features.watchstone;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.world.poi.PointOfInterestHelper;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.world.World;
import net.minecraft.world.poi.PointOfInterestType;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.block.registration.BlockEntityRegistryME;
import net.sevenstars.middleearth.common.feature.Feature;
import net.sevenstars.middleearth.common.registration.BlockRegistrar;
import net.sevenstars.middleearth.entity.EntitiesME;
import net.sevenstars.middleearth.utils.ItemTagsME;

public class WatchStone implements Feature {
    public static final Block BLOCK = BlockRegistrar.register("watch_stone", WatchStoneBlock::new,
            AbstractBlock.Settings.copy(Blocks.BLACKSTONE).nonOpaque().dropsNothing().pistonBehavior(PistonBehavior.BLOCK));
    public static final BlockEntityType<WatchStoneBlockEntity> BLOCK_ENTITY = BlockEntityRegistryME.register("watch_stone", WatchStoneBlockEntity::new, BLOCK);
    // Smaller than it looks, or it gets stuck in an open door
    public static final EntityType<WatchStoneEntity> ENTITY = EntitiesME.register("watch_stone",
            EntityType.Builder.create(WatchStoneEntity::new, SpawnGroup.MISC).dimensions(0.58f, 1.85f).eyeHeight(1.6f).makeFireImmune().maxTrackingRange(10));
    // So that those asleep nearby are quick to find
    static final RegistryKey<PointOfInterestType> ASLEEP = RegistryKey.of(RegistryKeys.POINT_OF_INTEREST_TYPE, MiddleEarth.id("sleeping_watch_stone"));

    @Override
    public void register() {
        FabricDefaultAttributeRegistry.register(ENTITY, WatchStoneEntity.setAttributes());
        PointOfInterestHelper.register(ASLEEP.getValue(), 0, 1, BLOCK.getStateManager().getStates().stream()
                .filter(state -> state.get(WatchStoneBlock.PHASE) == WatchStonePhase.ASLEEP && state.get(WatchStoneBlock.HALF) == DoubleBlockHalf.LOWER).toList());
        UseBlockCallback.EVENT.register(WatchStone::useBlock);
        PlayerBlockBreakEvents.AFTER.register(HomeWatch::afterBreak);
        ServerLivingEntityEvents.AFTER_DAMAGE.register((entity, source, base, taken, blocked) -> HomeWatch.afterHurt(entity, source));
        ServerLivingEntityEvents.AFTER_DEATH.register(HomeWatch::afterHurt);
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            HeartRitual.tickAll();
            BondEffects.tick(server);
        });
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> BondEffects.onJoin(handler.getPlayer()));
        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> BondEffects.applyHearts(newPlayer));
        ServerPlayerEvents.LEAVE.register(HeartRitual::onLeave);
        ServerLifecycleEvents.SERVER_STOPPING.register(server -> HeartRitual.cancelAll());
    }

    static MutableText message(String key, Object... args) {
        return Text.translatable("alert.middle-earth.watch_stone." + key, args);
    }

    static void tell(ServerPlayerEntity player, String key) {
        player.sendMessage(message(key), true);
    }

    // Not in the block, a sneaking player with something in the other hand would not get that far
    private static ActionResult useBlock(PlayerEntity player, World world, Hand hand, BlockHitResult hit) {
        if(hand != Hand.MAIN_HAND || player.isSpectator())
            return ActionResult.PASS;
        WatchStoneBlockEntity statue = WatchStoneBlock.statueAt(world, hit.getBlockPos());
        if(statue != null)
            return statue.use(player);
        return player.getMainHandStack().isIn(ItemTagsME.CHISELS) ? WatchStoneBlock.startCarving(player, world, hit.getBlockPos()) : ActionResult.PASS;
    }
}
