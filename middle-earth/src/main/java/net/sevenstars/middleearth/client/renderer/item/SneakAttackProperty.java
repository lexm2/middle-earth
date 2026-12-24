package net.sevenstars.middleearth.client.renderer.item;

import com.mojang.serialization.MapCodec;
import net.minecraft.client.render.item.property.bool.BooleanProperty;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.sevenstars.middleearth.item.items.weapons.CustomDaggerWeaponItem;
import org.jetbrains.annotations.Nullable;

public class SneakAttackProperty implements BooleanProperty {
    public static final MapCodec<SneakAttackProperty> CODEC = MapCodec.unit(new SneakAttackProperty());

    public MapCodec<SneakAttackProperty> getCodec() {
        return CODEC;
    }

    @Override
    public boolean test(ItemStack stack, @Nullable ClientWorld world, @Nullable LivingEntity entity, int seed, ItemDisplayContext displayContext) {
        return CustomDaggerWeaponItem.canSneakAttack(stack);
    }
}
