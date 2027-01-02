package net.sevenstars.middleearth.features.watchstone;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.entity.beasts.cave_troll.RiderSwing;
import net.sevenstars.middleearth.utils.ItemTagsME;

final class StoneSkin {
    private static final float ORDINARY_SHARE = 0.25f;
    private static final TagKey<DamageType> HARMLESS = TagKey.of(RegistryKeys.DAMAGE_TYPE, MiddleEarth.id("harmless_to_watch_stone"));
    private static final TagKey<DamageType> BREAKING_DAMAGE = TagKey.of(RegistryKeys.DAMAGE_TYPE, MiddleEarth.id("breaks_watch_stone"));
    private static final TagKey<EntityType<?>> BREAKING_MOBS = TagKey.of(RegistryKeys.ENTITY_TYPE, MiddleEarth.id("breaks_watch_stone"));

    private StoneSkin() {
    }

    // How much of the damage the stone takes
    static float share(DamageSource source) {
        if(source.isIn(HARMLESS))
            return 0;
        return breaksStone(source) ? 1 : ORDINARY_SHARE;
    }

    private static boolean breaksStone(DamageSource source) {
        if(source.isIn(BREAKING_DAMAGE) || isBreakingMob(source.getSource()) || isBreakingMob(source.getAttacker()))
            return true;
        // A rider's swing is the troll's blow, but its source names only the player
        if(source.getSource() instanceof PlayerEntity player && RiderSwing.isSteeringTroll(player))
            return true;
        ItemStack weapon = source.getWeaponStack();
        return weapon != null && (weapon.isIn(ItemTags.PICKAXES) || weapon.isIn(ItemTagsME.MACES));
    }

    private static boolean isBreakingMob(Entity entity) {
        return entity != null && entity.getType().isIn(BREAKING_MOBS);
    }
}
