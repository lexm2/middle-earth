package net.sevenstars.middleearth.features.npcs;

import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Hand;

public class NpcPrison {
    private static final String MAIN_KEY = "ConfiscatedMainHand";
    private static final String OFF_KEY = "ConfiscatedOffHand";

    private ItemStack confiscatedMain = ItemStack.EMPTY;
    private ItemStack confiscatedOff = ItemStack.EMPTY;

    public ItemStack confiscatedMain() {
        return confiscatedMain;
    }

    public ItemStack confiscatedOff() {
        return confiscatedOff;
    }

    // Stacks already taken stay taken
    public void disarm(MobEntity npc) {
        if(confiscatedMain.isEmpty())
            confiscatedMain = npc.getMainHandStack().copy();
        if(confiscatedOff.isEmpty())
            confiscatedOff = npc.getOffHandStack().copy();
        npc.setStackInHand(Hand.MAIN_HAND, ItemStack.EMPTY);
        npc.setStackInHand(Hand.OFF_HAND, ItemStack.EMPTY);
    }

    public void write(WriteView view) {
        view.put(MAIN_KEY, ItemStack.OPTIONAL_CODEC, confiscatedMain);
        view.put(OFF_KEY, ItemStack.OPTIONAL_CODEC, confiscatedOff);
    }

    public void read(ReadView view) {
        confiscatedMain = view.read(MAIN_KEY, ItemStack.OPTIONAL_CODEC).orElse(ItemStack.EMPTY);
        confiscatedOff = view.read(OFF_KEY, ItemStack.OPTIONAL_CODEC).orElse(ItemStack.EMPTY);
    }
}
