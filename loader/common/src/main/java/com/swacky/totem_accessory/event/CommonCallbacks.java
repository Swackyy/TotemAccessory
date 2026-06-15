package com.swacky.totem_accessory.event;

import com.swacky.ohmega.api.AccessoryHelper;
import com.swacky.totem_accessory.common.accessory.TotemBinding;
import net.minecraft.world.item.Items;

public class CommonCallbacks {
    public static void bindTotems() {
        AccessoryHelper.bindAccessory(Items.TOTEM_OF_UNDYING, new TotemBinding());
    }
}
