package net.sevenstars.middleearth.sound;

import net.sevenstars.middleearth.MiddleEarth;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class SoundsME {
    public static SoundEvent BELLOWS_PUSH = registerSoundEvent("bellows_push");

    public static SoundEvent CHISEL_ENCHANT = registerSoundEvent("chisel_enchant");
    public static SoundEvent CHISEL_HIT_FIRST = registerSoundEvent("chisel_hit_first");
    public static SoundEvent CHISEL_HIT_SECOND = registerSoundEvent("chisel_hit_second");
    public static SoundEvent CHISEL_HIT_THIRD = registerSoundEvent("chisel_hit_third");

    public static SoundEvent NAZGUL_FADE = registerSoundEvent("nazgul_fade");
    public static SoundEvent NAZGUL_SCREAM = registerSoundEvent("nazgul_scream");

    public static SoundEvent PIPE_EXHALE = registerSoundEvent("pipe_exhale");
    public static SoundEvent PIPE_REFILL = registerSoundEvent("pipe_refill");
    public static SoundEvent PIPE_IGNITE = registerSoundEvent( "pipe_ignite");
    public static SoundEvent PIPE_COUGH = registerSoundEvent("pipe_cough");

    public static SoundEvent ORC_DRUM = registerSoundEvent("orc_drum");

    public static SoundEvent GREAT_HORN_IDLE = registerSoundEvent("great_horn_idle");
    public static SoundEvent GREAT_HORN_CALL = registerSoundEvent("great_horn_call");
    public static SoundEvent GREAT_HORN_HURT = registerSoundEvent("great_horn_hurt");
    public static SoundEvent GREAT_HORN_DEATH = registerSoundEvent("great_horn_death");

    public static SoundEvent CAVE_TROLL_DEATH = registerSoundEvent("cave_troll_death");
    public static SoundEvent CAVE_TROLL_HURT = registerSoundEvent("cave_troll_hurt");
    public static SoundEvent CAVE_TROLL_IDLE = registerSoundEvent("cave_troll_idle");
    public static SoundEvent CAVE_TROLL_ROAR = registerSoundEvent("cave_troll_roar");
    public static SoundEvent CAVE_TROLL_STEP = registerSoundEvent("cave_troll_step");
    public static SoundEvent TROLL_SLAM = registerSoundEvent("troll_slam");

    public static SoundEvent SOUNDING_KNOCK = registerSoundEvent("sounding_knock");
    public static SoundEvent SOUNDING_HOLLOW = registerSoundEvent("sounding_hollow");
    public static SoundEvent SOUNDING_WATER = registerSoundEvent("sounding_water");
    public static SoundEvent SOUNDING_LAVA = registerSoundEvent("sounding_lava");
    public static SoundEvent SOUNDING_ORE = registerSoundEvent("sounding_ore");
    public static SoundEvent SOUNDING_COMMON_METAL = registerSoundEvent("sounding_common_metal");
    public static SoundEvent SOUNDING_PRECIOUS_METAL = registerSoundEvent("sounding_precious_metal");
    public static SoundEvent SOUNDING_GEM = registerSoundEvent("sounding_gem");
    public static SoundEvent SOUNDING_STRANGE = registerSoundEvent("sounding_strange");
    public static SoundEvent SOUNDING_COAL = registerSoundEvent("sounding_coal");
    public static SoundEvent SOUNDING_LEAD = registerSoundEvent("sounding_lead");
    public static SoundEvent SOUNDING_IRON = registerSoundEvent("sounding_iron");
    public static SoundEvent SOUNDING_COPPER = registerSoundEvent("sounding_copper");
    public static SoundEvent SOUNDING_TIN = registerSoundEvent("sounding_tin");
    public static SoundEvent SOUNDING_GOLD = registerSoundEvent("sounding_gold");
    public static SoundEvent SOUNDING_SILVER = registerSoundEvent("sounding_silver");
    public static SoundEvent SOUNDING_EMERALD = registerSoundEvent("sounding_emerald");
    public static SoundEvent SOUNDING_RUBY = registerSoundEvent("sounding_ruby");
    public static SoundEvent SOUNDING_SAPPHIRE = registerSoundEvent("sounding_sapphire");
    public static SoundEvent SOUNDING_ADAMANT = registerSoundEvent("sounding_adamant");
    public static SoundEvent SOUNDING_MITHRIL = registerSoundEvent("sounding_mithril");

    private static SoundEvent registerSoundEvent(String name) {
        Identifier id = Identifier.of(MiddleEarth.MOD_ID, name);
        return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));
    }

    public static void registerModSounds() {
        MiddleEarth.LOGGER.logDebugMsg("Registering Mod SoundEvents for " + MiddleEarth.MOD_ID);
    }
}
