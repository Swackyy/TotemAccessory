package com.swacky.totem_accessory.datagen.server;

import com.swacky.ohmega.api.common.accessorytype.AccessoryType;
import com.swacky.ohmega.api.datagen.server.AccessoryTypeProvider;
import com.swacky.totem_accessory.common.TotemAccessoryCommon;
import net.minecraft.data.PackOutput;

public class TotemAccessoryTypeProvider extends AccessoryTypeProvider {
    public TotemAccessoryTypeProvider(PackOutput output) {
        super(output, TotemAccessoryCommon.MODID);
    }

    @Override
    public void addTypes() {
        add("totem", new AccessoryType.Builder()
                .emptySlotPath("accessory_slot_totem"));
    }
}
