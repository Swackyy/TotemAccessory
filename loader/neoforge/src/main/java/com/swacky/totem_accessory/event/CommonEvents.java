package com.swacky.totem_accessory.event;

import com.swacky.ohmega.api.event.AccessoryOverrideTypesEvent;
import com.swacky.ohmega.common.accessorytype.AccessoryType;
import com.swacky.totem_accessory.common.TotemAccessoryCommon;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;

@EventBusSubscriber(modid = TotemAccessoryCommon.MODID)
public class CommonEvents {
    @SubscribeEvent
    public static void onAddPackFinders(AddPackFindersEvent event) {
        event.addPackFinders(
            Identifier.fromNamespaceAndPath(TotemAccessoryCommon.MODID, "resourcepacks/totem_type"),
            PackType.SERVER_DATA,
            Component.translatable("dataPack.totem_type.name"),
            PackSource.FEATURE,
            false,
            Pack.Position.TOP);
    }

    @SubscribeEvent
    public static void onOverrideAccessoryTypes(AccessoryOverrideTypesEvent event) {
        for (Item item : TotemAccessoryCommon.BOUND_ITEMS) {
            event.overrideRemaps.put(item, AccessoryType.UTILITY.get());
        }
    }

    @SubscribeEvent
    public static void onServerStart(ServerStartedEvent event) {
        CommonCallbacks.bindTotems();
    }
}
