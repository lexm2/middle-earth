package net.sevenstars.middleearth.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.player.PlayerEntity;
import net.sevenstars.middleearth.entity.beasts.cave_troll.CaveTrollEntity;
import net.sevenstars.middleearth.entity.beasts.fell_beast.FellBeastEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(MobEntity.class)
public class MobEntityMixin {
    // A rider is out of reach, so hostile mobs target the mount instead
    @ModifyReturnValue(method = "getTarget", at = @At("RETURN"))
    private LivingEntity targetMountOverRider(LivingEntity target) {
        Entity self = (Entity)(Object)this;
        if(self instanceof Monster && target instanceof PlayerEntity player && player.getVehicle() instanceof LivingEntity mount
                && (mount instanceof CaveTrollEntity || mount instanceof FellBeastEntity)
                && mount != self && mount.isAlive() && !mount.hasPassenger(self)) {
            return mount;
        }
        return target;
    }
}
