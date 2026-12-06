package net.sevenstars.middleearth.features.npcs.classes.data;

import com.mojang.serialization.Codec;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.util.collection.WeightedPool;
import net.sevenstars.middleearth.item.utils.TwoHandedItems;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

// Each slot draws its stack from its own weighted pool, in the order the slots were added.
// The stacks are shared, so copy one before handing it to an npc
public record Gear(Map<EquipmentSlot, WeightedPool<ItemStack>> slots) {
    // Optional codec: an empty stack is a weighted "nothing"
    public static final Codec<Gear> CODEC = Codec.unboundedMap(EquipmentSlot.CODEC, WeightedPool.createNonEmptyCodec(ItemStack.OPTIONAL_CODEC))
            .<Gear>xmap(slots -> new Gear(slots), gear -> gear.slots());

    // No slots
    public static final Gear EMPTY = new Gear(Map.of());

    public Gear {
        slots = Collections.unmodifiableMap(new LinkedHashMap<>(slots));
    }

    // The off hand stays empty next to a two-handed weapon
    public void equip(LivingEntity entity) {
        slots.forEach((slot, pool) -> {
            if(slot != EquipmentSlot.OFFHAND)
                entity.equipStack(slot, pool.get(entity.getRandom()).copy());
        });
        WeightedPool<ItemStack> offHand = slots.get(EquipmentSlot.OFFHAND);
        if(offHand != null && !TwoHandedItems.isTwoHanded(entity.getMainHandStack()))
            entity.equipStack(EquipmentSlot.OFFHAND, offHand.get(entity.getRandom()).copy());
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GearPool pool() {
        return new GearPool();
    }

    public static class Builder {
        private final Map<EquipmentSlot, WeightedPool<ItemStack>> slots = new LinkedHashMap<>();

        private Builder() {
        }

        public Builder add(EquipmentSlot slot, ItemConvertible item, GearLook... looks) {
            return add(slot, pool().add(item, looks));
        }

        public Builder none(EquipmentSlot slot) {
            return add(slot, pool().none());
        }

        public Builder add(EquipmentSlot slot, GearPool pool) {
            if(slots.put(slot, pool.build(slot)) != null)
                throw new IllegalStateException("Gear slot " + slot.asString() + " is set twice");
            return this;
        }

        public Gear build() {
            return new Gear(slots);
        }
    }
}
