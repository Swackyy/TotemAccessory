package com.swacky.totem_accessory.event;

import com.swacky.ohmega.api.common.accessorytype.AccessoryType;
import com.swacky.ohmega.api.event.AccessoryBindEvent;
import com.swacky.ohmega.api.event.AccessoryOverrideTypesEvent;
import com.swacky.totem_accessory.common.TotemAccessoryCommon;
import it.unimi.dsi.fastutil.booleans.BooleanObjectPair;
import net.minecraft.world.item.Item;

import java.util.Map;

public class CommonEvents {
    private static boolean bootstrapped = false;

    public static void bootstrap() {
        if (!bootstrapped) {
            bootstrapped = true;

            AccessoryBindEvent.EVENT.register(CommonEvents::onBindAccessories);
            AccessoryOverrideTypesEvent.EVENT.register(CommonEvents::onOverrideAccessoryTypes);
        } else {
            throw new RuntimeException("Cannot bootstrap " + CommonEvents.class.getName() + " multiple times");
        }
    }

    private static void onBindAccessories() {
        CommonCallbacks.bindTotems();
    }

    private static void onOverrideAccessoryTypes(Map<Item, BooleanObjectPair<AccessoryType>> map) {
        for(Item item : TotemAccessoryCommon.BOUND_ITEMS) {
            map.put(item, BooleanObjectPair.of(false, AccessoryType.UTILITY.get()));
        }
    }
}
