package net.sevenstars.middleearth.utils;

import net.minecraft.block.Block;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.sevenstars.middleearth.MiddleEarth;

public class BlockTagsME {
    public static TagKey<Block> CURTAINS = TagKey.of(RegistryKeys.BLOCK, MiddleEarth.id("curtains"));
    public static TagKey<Block> SMALL_CURTAINS = TagKey.of(RegistryKeys.BLOCK, MiddleEarth.id("small_curtains"));
    public static TagKey<Block> FARMLANDS = TagKey.of(RegistryKeys.BLOCK, MiddleEarth.id("farmlands"));
    public static TagKey<Block> COBWEBS = TagKey.of(RegistryKeys.BLOCK, MiddleEarth.id("cobwebs"));
    public static TagKey<Block> NOT_MINEABLE_WITH_PICKAXE = TagKey.of(RegistryKeys.BLOCK, MiddleEarth.id("not_mineable_with_pickaxe"));

    public static TagKey<Block> TIN_ORES = TagKey.of(RegistryKeys.BLOCK, MiddleEarth.id("tin_ores"));
    public static TagKey<Block> LEAD_ORES = TagKey.of(RegistryKeys.BLOCK, MiddleEarth.id("lead_ores"));
    public static TagKey<Block> SILVER_ORES = TagKey.of(RegistryKeys.BLOCK, MiddleEarth.id("silver_ores"));
    public static TagKey<Block> MITHRIL_ORES = TagKey.of(RegistryKeys.BLOCK, MiddleEarth.id("mithril_ores"));
    public static TagKey<Block> ADAMANT_ORES = TagKey.of(RegistryKeys.BLOCK, MiddleEarth.id("adamant_ores"));
    public static TagKey<Block> RUBY_ORES = TagKey.of(RegistryKeys.BLOCK, MiddleEarth.id("ruby_ores"));
    public static TagKey<Block> SAPPHIRE_ORES = TagKey.of(RegistryKeys.BLOCK, MiddleEarth.id("sapphire_ores"));
}
