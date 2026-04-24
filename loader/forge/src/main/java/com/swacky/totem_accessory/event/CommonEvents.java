package com.swacky.totem_accessory.event;

import com.swacky.ohmega.api.event.AccessoryOverrideTypesEvent;
import com.swacky.ohmega.common.accessorytype.AccessoryType;
import com.swacky.totem_accessory.common.TotemAccessoryCommon;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackSelectionConfig;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.world.item.Item;
import net.minecraftforge.event.AddPackFindersEvent;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;

import java.util.Optional;

@Mod.EventBusSubscriber(modid = TotemAccessoryCommon.MODID)
public class CommonEvents {
    @SubscribeEvent
    public static void onAddPackFinders(AddPackFindersEvent event) {
        if (event.getPackType() == PackType.SERVER_DATA) {
            event.addRepositorySource(consumer -> {
                Pack pack = Pack.readMetaAndCreate(
                        new PackLocationInfo(
                                TotemAccessoryCommon.id("totem_type").toString(),
                                Component.translatable("dataPack.totem_type.name"),
                                PackSource.FEATURE,
                                Optional.empty()),
                        new PathPackResources.PathResourcesSupplier(
                                ModList.get().getModFileById(TotemAccessoryCommon.MODID).getFile().findResource("resourcepacks/totem_type")),
                        PackType.SERVER_DATA,
                        new PackSelectionConfig(false, Pack.Position.TOP, false));

                if (pack != null) {
                    consumer.accept(pack);
                }
            });
        }
    }

    @SubscribeEvent
    public static void onOverrideAccessoryTypes(AccessoryOverrideTypesEvent event) {
        for (Item item : TotemAccessoryCommon.BOUND_ITEMS) {
            event.overrides.put(item, AccessoryType.UTILITY.get());
        }
    }

    @SubscribeEvent
    public static void onServerStart(ServerStartedEvent event) {
        CommonCallbacks.bindTotems();
    }
}
