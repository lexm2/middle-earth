package net.sevenstars.middleearth.item.items.weapons.artefacts;

import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ToolMaterial;
import net.minecraft.world.World;
import net.sevenstars.middleearth.item.DataComponentTypesME;
import net.sevenstars.middleearth.item.items.weapons.CustomSwordWeaponItem;

public class NazgulSwordItem extends CustomSwordWeaponItem {
    private static final int FLAME_TICKS = 200;

    public NazgulSwordItem(ToolMaterial toolMaterial, Item.Settings settings) {
        super(toolMaterial, settings);
    }

    @Override
    public void postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        super.postHit(stack, target, attacker);
        stack.set(DataComponentTypesME.TASTED_BLOOD_AT, attacker.getEntityWorld().getTime());
    }

    public static boolean hasTastedBlood(ItemStack stack, World world) {
        Long tastedAt = stack.get(DataComponentTypesME.TASTED_BLOOD_AT);
        return tastedAt != null && world.getTime() - tastedAt < FLAME_TICKS;
    }
}
