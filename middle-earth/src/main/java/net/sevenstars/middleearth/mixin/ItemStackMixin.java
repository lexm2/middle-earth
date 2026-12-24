package net.sevenstars.middleearth.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.item.ItemStack;
import net.sevenstars.middleearth.item.utils.ArtefactDurability;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ItemStack.class)
public class ItemStackMixin {

    @ModifyVariable(method = "onDurabilityChange", at = @At("HEAD"), argsOnly = true)
    private int surviveBreaking(int damage) {
        ItemStack stack = (ItemStack)(Object)this;
        return ArtefactDurability.survivesBreaking(stack) ? ArtefactDurability.capDamage(stack, damage) : damage;
    }

    @ModifyExpressionValue(method = {"applyAttributeModifier", "applyAttributeModifiers"}, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/item/ItemStack;getOrDefault(Lnet/minecraft/component/ComponentType;Ljava/lang/Object;)Ljava/lang/Object;"))
    private Object weakenWhenBroken(Object modifiers) {
        return ArtefactDurability.isBroken((ItemStack)(Object)this) ? ArtefactDurability.BROKEN_MODIFIERS : modifiers;
    }

    @ModifyReturnValue(method = "isItemBarVisible", at = @At("RETURN"))
    private boolean hideBarWhenBroken(boolean visible) {
        ItemStack stack = (ItemStack)(Object)this;
        return ArtefactDurability.survivesBreaking(stack) ? ArtefactDurability.isBarVisible(stack) : visible;
    }
}
