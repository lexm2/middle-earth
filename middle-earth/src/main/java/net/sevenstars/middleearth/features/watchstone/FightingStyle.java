package net.sevenstars.middleearth.features.watchstone;

import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.sevenstars.middleearth.utils.ItemTagsME;

// How it strikes, by what it holds
public enum FightingStyle {
    FISTS(0.83, 1, 20, 6, StatuePose.FOLDED, SoundEvents.ENTITY_IRON_GOLEM_ATTACK),
    SWEEP(1.6, 1, 20, 6, StatuePose.PLANTED, SoundEvents.ENTITY_PLAYER_ATTACK_SWEEP),
    // An axe takes a shield down by itself
    CHOP(1.4, 1.5, 26, 8, StatuePose.PLANTED, SoundEvents.ENTITY_PLAYER_ATTACK_STRONG),
    THRUST(2.6, 1, 20, 5, StatuePose.UPRIGHT, SoundEvents.ITEM_SPEAR_ATTACK.value()),
    SLAM(1.2, 1.5, 32, 9, StatuePose.SHOULDERED, SoundEvents.ITEM_MACE_SMASH_GROUND),
    STAB(0.83, 0.6, 10, 3, StatuePose.PLANTED, SoundEvents.ENTITY_PLAYER_ATTACK_STRONG);

    // From its sides, where it starts a blow
    final double reach;
    final double strength;
    final int cooldown;
    // When it lands in its animation
    final int lands;
    // Until a chisel gives it another
    final StatuePose restingPose;
    final SoundEvent sound;

    FightingStyle(double reach, double strength, int cooldown, int lands, StatuePose restingPose, SoundEvent sound) {
        this.reach = reach;
        this.strength = strength;
        this.cooldown = cooldown;
        this.lands = lands;
        this.restingPose = restingPose;
        this.sound = sound;
    }

    // Maces first, some of them are axes too
    public static FightingStyle of(ItemStack weapon) {
        if(weapon.isIn(ItemTagsME.MACES))
            return SLAM;
        if(weapon.isIn(ItemTagsME.DAGGERS))
            return STAB;
        if(weapon.isIn(ItemTags.SPEARS) || weapon.isIn(ItemTags.TRIDENT_ENCHANTABLE))
            return THRUST;
        if(weapon.isIn(ItemTags.AXES))
            return CHOP;
        return weapon.isIn(ItemTags.SWORDS) ? SWEEP : FISTS;
    }

    static boolean isWeapon(ItemStack stack) {
        return of(stack) != FISTS;
    }
}
