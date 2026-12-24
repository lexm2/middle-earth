package net.sevenstars.middleearth.item.dataComponents;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.EntityType;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;

public record BaneDataComponent(TagKey<EntityType<?>> targets, float bonusDamage, boolean breaksOnHit) {
    public static final Codec<BaneDataComponent> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            TagKey.codec(RegistryKeys.ENTITY_TYPE).fieldOf("targets").forGetter(BaneDataComponent::targets),
            Codec.FLOAT.fieldOf("bonus_damage").forGetter(BaneDataComponent::bonusDamage),
            Codec.BOOL.optionalFieldOf("breaks_on_hit", false).forGetter(BaneDataComponent::breaksOnHit)
    ).apply(instance, BaneDataComponent::new));
}
