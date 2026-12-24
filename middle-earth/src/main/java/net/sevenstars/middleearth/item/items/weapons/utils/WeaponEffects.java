package net.sevenstars.middleearth.item.items.weapons.utils;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.ItemStack;
import net.sevenstars.middleearth.item.DataComponentTypesME;
import net.sevenstars.middleearth.item.dataComponents.BaneDataComponent;
import net.sevenstars.middleearth.item.utils.ArtefactDurability;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class WeaponEffects {
    public static float getBonusDamage(ItemStack stack, Entity target) {
        BaneDataComponent bane = getBaneOf(stack, target);
        return bane == null ? 0 : bane.bonusDamage();
    }

    public static void onHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if(ArtefactDurability.isBroken(stack)) return;

        for(StatusEffectInstance effect : stack.getOrDefault(DataComponentTypesME.ON_HIT_EFFECTS, List.<StatusEffectInstance>of())) {
            target.addStatusEffect(new StatusEffectInstance(effect), attacker);
        }

        BaneDataComponent bane = getBaneOf(stack, target);
        if(bane != null && bane.breaksOnHit() && !attacker.isInCreativeMode()) {
            ArtefactDurability.setBroken(stack);
        }
    }

    @Nullable
    private static BaneDataComponent getBaneOf(ItemStack stack, Entity target) {
        BaneDataComponent bane = stack.get(DataComponentTypesME.BANE);
        return bane != null && target.getType().isIn(bane.targets()) && !ArtefactDurability.isBroken(stack) ? bane : null;
    }
}
