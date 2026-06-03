package com.swacky.totem_accessory.event;

import com.swacky.ohmega.api.common.item.Accessories;
import com.swacky.totem_accessory.common.TotemAccessoryCommon;
import com.swacky.totem_accessory.common.accessory.TotemBinding;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;

public class CommonCallbacks {
    public static void bindTotems() {
        for (Item item : BuiltInRegistries.ITEM) {
            if (item.components().has(DataComponents.DEATH_PROTECTION)) {
                TotemAccessoryCommon.BOUND_ITEMS.add(item);

                Accessories.bind(item, new TotemBinding());
            }
        }
    }
}
