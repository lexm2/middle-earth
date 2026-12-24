package net.sevenstars.middleearth.item.items.weapons.artefacts;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ToolMaterial;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.sevenstars.middleearth.item.DataComponentTypesME;
import net.sevenstars.middleearth.item.items.weapons.CustomDaggerWeaponItem;
import net.sevenstars.middleearth.item.utils.ArtefactDurability;
import net.sevenstars.middleearth.world.biomes.BiomeTagsME;
import org.jetbrains.annotations.Nullable;

public class MorgulKnifeItem extends CustomDaggerWeaponItem {
    public MorgulKnifeItem(ToolMaterial toolMaterial, Item.Settings settings) {
        super(toolMaterial, settings);
    }

    // The point stays in the first victim and takes the effects with it, a second stab only breaks the blade
    @Override
    public void postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        super.postHit(stack, target, attacker);
        if(attacker.isInCreativeMode() || ArtefactDurability.isBroken(stack)) return;

        if(isSpent(stack)) {
            ArtefactDurability.setBroken(stack);
        } else {
            stack.remove(DataComponentTypesME.ON_HIT_EFFECTS);
        }
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerWorld world, Entity entity, @Nullable EquipmentSlot slot) {
        super.inventoryTick(stack, world, entity, slot);
        boolean held = slot == EquipmentSlot.MAINHAND || slot == EquipmentSlot.OFFHAND;
        boolean canCrumble = isSpent(stack) && stack.isDamageable() && !ArtefactDurability.isBroken(stack);
        if(held && canCrumble && isInDaylight(world, entity)) {
            ArtefactDurability.setBroken(stack);
            world.spawnParticles(ParticleTypes.SMOKE, entity.getX(), entity.getBodyY(0.6), entity.getZ(), 15, 0.3, 0.2, 0.3, 0.01);
            world.playSound(null, entity.getBlockPos(), SoundEvents.BLOCK_FIRE_EXTINGUISH, SoundCategory.PLAYERS, 0.5f, 1.5f);
        }
    }

    // The sun has no power over Mordor and the other dark lands
    private static boolean isInDaylight(ServerWorld world, Entity entity) {
        return world.isDay() && world.isSkyVisible(BlockPos.ofFloored(entity.getEyePos()))
                && !world.getBiome(entity.getBlockPos()).isIn(BiomeTagsME.IN_DARKNESS);
    }

    private static boolean isSpent(ItemStack stack) {
        return !stack.contains(DataComponentTypesME.ON_HIT_EFFECTS);
    }
}
