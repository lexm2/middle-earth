package net.sevenstars.middleearth.features.sounding.item;

import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.block.BlockState;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.TooltipDisplayComponent;
import net.minecraft.component.type.UseCooldownComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.item.ToolMaterial;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.features.sounding.Echo;
import net.sevenstars.middleearth.features.sounding.Hearing;
import net.sevenstars.middleearth.features.sounding.network.SoundingPacket;
import net.sevenstars.middleearth.sound.SoundsME;

import java.util.Optional;
import java.util.function.Consumer;

public class SoundingHammerItem extends Item {
    // Shared, so carrying several hammers does not get around it
    private static final Identifier COOLDOWN_GROUP = MiddleEarth.id("sounding_hammer");
    private static final float COOLDOWN_SECONDS = 20;
    // When nothing answers
    private static final int SILENT_COOLDOWN_TICKS = 6 * 20;

    private final int depth;
    private final int radius;
    private final Hearing hearing;

    public SoundingHammerItem(Settings settings, ToolMaterial material, int depth, int radius, Hearing hearing) {
        super(settings.maxDamage(material.durability()).repairable(material.repairItems())
                .component(DataComponentTypes.USE_COOLDOWN, new UseCooldownComponent(COOLDOWN_SECONDS, Optional.of(COOLDOWN_GROUP))));
        this.depth = depth;
        this.radius = radius;
        this.hearing = hearing;
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();
        BlockPos pos = context.getBlockPos();
        PlayerEntity player = context.getPlayer();
        if (player == null || !isRock(world.getBlockState(pos)))
            return ActionResult.PASS;

        // All on the server, which can refuse a tap the client allows
        if (world instanceof ServerWorld serverWorld) {
            world.playSound(null, pos, SoundsME.SOUNDING_KNOCK, SoundCategory.PLAYERS, Echo.VOLUME, 1.0f);

            Optional<Echo> echo = Echo.find(world, pos, context.getSide(), depth, radius, hearing);
            // Vanilla only starts the cooldown itself for use in the air
            ItemStack stack = context.getStack();
            UseCooldownComponent cooldown = stack.get(DataComponentTypes.USE_COOLDOWN);
            if (cooldown != null) {
                if (echo.isPresent())
                    cooldown.set(stack, player);
                else
                    player.getItemCooldownManager().set(stack, SILENT_COOLDOWN_TICKS);
            }

            SoundingPacket packet = new SoundingPacket(context.getHitPos(), context.getSide(), echo);
            // The echo can come from as deep as the hammer reaches
            double range = SoundsME.SOUNDING_KNOCK.getDistanceToTravel(Echo.VOLUME) + depth;
            for (ServerPlayerEntity listener : PlayerLookup.around(serverWorld, context.getHitPos(), range)) {
                ServerPlayNetworking.send(listener, packet);
            }
            stack.damage(1, player, context.getHand());
        }
        return ActionResult.SUCCESS;
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, TooltipDisplayComponent displayComponent, Consumer<Text> textConsumer, TooltipType type) {
        textConsumer.accept(Text.translatable("tooltip." + MiddleEarth.MOD_ID + ".sounding_hammer").formatted(Formatting.GRAY));
        textConsumer.accept(Text.translatable("tooltip." + MiddleEarth.MOD_ID + ".sounding_hammer_learn").formatted(Formatting.GRAY));
        super.appendTooltip(stack, context, displayComponent, textConsumer, type);
    }

    private static boolean isRock(BlockState state) {
        return state.isIn(BlockTags.PICKAXE_MINEABLE) && state.isOpaqueFullCube();
    }
}
