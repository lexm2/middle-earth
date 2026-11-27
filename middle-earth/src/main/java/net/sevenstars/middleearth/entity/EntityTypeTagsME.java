package net.sevenstars.middleearth.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.sevenstars.middleearth.MiddleEarth;

public class EntityTypeTagsME {
    public static TagKey<EntityType<?>> UNGOLIENI = of("ungolieni");
    public static TagKey<EntityType<?>> SHADOW_BEASTS = of("shadow_beasts");
    public static TagKey<EntityType<?>> NPC_ENEMIES = of("npc_enemies");
    public static TagKey<EntityType<?>> CAN_WEAR_GOAT_ARMOR = of("can_wear_goat_armor");
    public static TagKey<EntityType<?>> CAN_WEAR_WARG_ARMOR = of("can_wear_warg_armor");
    public static TagKey<EntityType<?>> CAN_WEAR_GREAT_HORN_ARMOR = of("can_wear_great_horn_armor");

    private static TagKey<EntityType<?>> of(String id) {
        return TagKey.of(RegistryKeys.ENTITY_TYPE, Identifier.of(MiddleEarth.MOD_ID, id));
    }
}
