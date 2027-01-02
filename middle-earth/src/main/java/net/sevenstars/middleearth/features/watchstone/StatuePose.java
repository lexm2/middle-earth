package net.sevenstars.middleearth.features.watchstone;

import com.mojang.serialization.Codec;
import net.minecraft.item.ItemStack;
import net.minecraft.util.StringIdentifiable;

// In the order a chisel goes through them. Those with a weapon only while it holds one, and the others only without
public enum StatuePose implements StringIdentifiable {
    FOLDED("folded", false),
    GUARD("guard", false),
    // Like the Argonath
    WARDING("warding", false),
    OATH("oath", false),
    POINTING("pointing", false),
    MOURNING("mourning", false),
    // Like the Púkel-men
    SEATED("seated", false),
    PLANTED("planted", true),
    UPRIGHT("upright", true),
    SHOULDERED("shouldered", true),
    SALUTING("saluting", true),
    LEVELLED("levelled", true),
    RAISED("raised", true);

    public static final Codec<StatuePose> CODEC = StringIdentifiable.createCodec(StatuePose::values);

    private final String name;
    private final boolean armed;

    StatuePose(String name, boolean armed) {
        this.name = name;
        this.armed = armed;
    }

    StatuePose next(ItemStack weapon) {
        StatuePose next = this;
        do {
            next = values()[(next.ordinal() + 1) % values().length];
        } while(!next.suits(weapon));
        return next;
    }

    // For when it is given a weapon, or has it taken
    StatuePose fitting(ItemStack weapon) {
        return suits(weapon) ? this : FightingStyle.of(weapon).restingPose;
    }

    private boolean suits(ItemStack weapon) {
        // The head of a mace would be in the ground
        if(this == PLANTED && FightingStyle.of(weapon) == FightingStyle.SLAM)
            return false;
        return armed != weapon.isEmpty();
    }

    @Override
    public String asString() {
        return name;
    }
}
