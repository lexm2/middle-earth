package net.sevenstars.middleearth.features.npcs.classes.data;

import com.google.common.math.IntMath;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.util.collection.WeightedPool;

import java.util.ArrayList;
import java.util.List;

// What one gear slot can hold. The stacks an item's looks make share that item's weight
public class GearPool {
    private static final int MAX_WEIGHT = 1000;

    private final List<Entry> entries = new ArrayList<>();

    GearPool() {
    }

    public GearPool add(ItemConvertible item, GearLook... looks) {
        return add(item, 1, looks);
    }

    public GearPool add(ItemConvertible item, int weight, GearLook... looks) {
        // A bare colour written where the weight goes
        if(weight < 1 || weight > MAX_WEIGHT)
            throw new IllegalArgumentException("Gear weight " + weight + " is out of range");
        List<ItemStack> stacks = List.of(new ItemStack(item));
        for(GearLook look : looks)
            stacks = stacks.stream().flatMap(stack -> look.variants(stack).stream()).toList();
        for(Entry entry : entries) {
            if(ItemStack.stacksEqual(entry.stacks(), stacks))
                throw new IllegalArgumentException("Gear row for " + item + " is written twice, give it a weight instead");
        }
        entries.add(new Entry(stacks, weight));
        return this;
    }

    // Empty slot
    public GearPool none() {
        return none(1);
    }

    public GearPool none(int weight) {
        entries.add(new Entry(List.of(ItemStack.EMPTY), weight));
        return this;
    }

    // Every weight is scaled up so the stacks of one item can split its weight in whole numbers
    WeightedPool<ItemStack> build(EquipmentSlot slot) {
        for(Entry entry : entries) {
            for(ItemStack stack : entry.stacks()) {
                // Items that cannot be worn, like weapons and tools, fit any slot
                EquippableComponent equippable = stack.get(DataComponentTypes.EQUIPPABLE);
                if(equippable != null && equippable.slot() != slot)
                    throw new IllegalArgumentException(stack.getItem() + " is worn in " + equippable.slot().asString() + ", not " + slot.asString());
            }
        }
        int scale = 1;
        for(Entry entry : entries) {
            int variants = entry.stacks().size();
            scale = scale / IntMath.gcd(scale, variants) * variants;
        }
        WeightedPool.Builder<ItemStack> stacks = WeightedPool.builder();
        for(Entry entry : entries) {
            for(ItemStack stack : entry.stacks())
                stacks.add(stack, entry.weight() * scale / entry.stacks().size());
        }
        return stacks.build();
    }

    private record Entry(List<ItemStack> stacks, int weight) {
    }
}
