package net.sevenstars.middleearth.client.renderer.item;

import com.mojang.serialization.MapCodec;
import net.minecraft.client.render.item.property.bool.BooleanProperty;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.TypeFilter;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.sevenstars.middleearth.entity.npcs.NpcEntity;
import net.sevenstars.middleearth.item.items.weapons.artefacts.ArtefactGlow;
import net.sevenstars.middleearth.item.items.weapons.artefacts.NazgulSwordItem;
import net.sevenstars.middleearth.resources.datas.races.RaceUtil;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

public record ArtefactGlowProperty(ArtefactGlow glow) implements BooleanProperty {
    public static final MapCodec<ArtefactGlowProperty> CODEC = ArtefactGlow.CODEC.fieldOf("glow")
            .xmap(ArtefactGlowProperty::new, ArtefactGlowProperty::glow);

    private static final int ORC_RANGE = 50;
    private static final int ORC_CHECK_INTERVAL = 20;
    // Models are tested every frame, so each holder's result is kept until the next interval
    private static final Map<LivingEntity, OrcCheck> ORC_CHECKS = new WeakHashMap<>();

    public MapCodec<ArtefactGlowProperty> getCodec() {
        return CODEC;
    }

    @Override
    public boolean test(ItemStack stack, @Nullable ClientWorld world, @Nullable LivingEntity entity, int seed, ItemDisplayContext displayContext) {
        if(entity == null) return false;

        World holderWorld = entity.getEntityWorld();
        BlockPos eyePos = BlockPos.ofFloored(entity.getEyePos());
        return switch(glow) {
            case NEAR_ORCS -> isNearOrcs(entity);
            case AFTER_BLOOD -> NazgulSwordItem.hasTastedBlood(stack, holderWorld);
            case IN_DARK -> holderWorld.getLightLevel(eyePos) <= 7;
            case UNDER_CLEAR_SKY -> holderWorld.isSkyVisible(eyePos) && !holderWorld.isRaining();
        };
    }

    private static boolean isNearOrcs(LivingEntity holder) {
        int interval = holder.age / ORC_CHECK_INTERVAL;
        OrcCheck check = ORC_CHECKS.get(holder);
        if(check == null || check.interval != interval) {
            check = new OrcCheck(interval, findOrc(holder));
            ORC_CHECKS.put(holder, check);
        }
        return check.found;
    }

    private static boolean findOrc(LivingEntity holder) {
        List<NpcEntity> found = new ArrayList<>(1);
        holder.getEntityWorld().collectEntitiesByType(TypeFilter.instanceOf(NpcEntity.class), holder.getBoundingBox().expand(ORC_RANGE),
                npc -> npc != holder && npc.isAlive() && RaceUtil.getRaceType(npc).isOrcish(), found, 1);
        return !found.isEmpty();
    }

    private record OrcCheck(int interval, boolean found) {}
}
