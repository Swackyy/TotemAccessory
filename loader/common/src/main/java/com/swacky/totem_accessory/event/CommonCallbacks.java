package com.swacky.totem_accessory.event;

import com.swacky.ohmega.api.AccessoryHelper;
import com.swacky.totem_accessory.common.accessory.TotemBinding;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;

public class CommonCallbacks {
    public static void onPostItemRegistry(Registry<Item> registry) {
        for (Item item : registry) {
            if (item.components().has(DataComponents.DEATH_PROTECTION)) {
                AccessoryHelper.bindAccessory(item, new TotemBinding());
            }
        }
    }
}
