package com.swacky.totem_accessory.event;

import com.swacky.ohmega.api.event.AccessoryOverrideTypesEvent;
import com.swacky.ohmega.common.accessorytype.AccessoryType;
import com.swacky.totem_accessory.common.TotemAccessoryCommon;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.item.Item;

import java.util.Map;

public class CommonEvents {
    private static boolean bootstrapped = false;

    public static void bootstrap() {
        if (!bootstrapped) {
            bootstrapped = true;

            AccessoryOverrideTypesEvent.EVENT.register(CommonEvents::onOverrideAccessoryTypes);
            ServerLifecycleEvents.SERVER_STARTING.register(CommonEvents::onServerStart);
        } else {
            throw new RuntimeException("Cannot bootstrap " + CommonEvents.class.getName() + " multiple times");
        }
    }

    private static void onOverrideAccessoryTypes(Map<Item, AccessoryType> map) {
        for(Item item : TotemAccessoryCommon.BOUND_ITEMS) {
            map.put(item, AccessoryType.UTILITY.get());
        }
    }

    private static void onServerStart(MinecraftServer server) {
        CommonCallbacks.bindTotems();
    }
}
