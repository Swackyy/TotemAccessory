package com.swacky.totem_accessory.common;

import com.swacky.totem_accessory.event.CommonEvents;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.FabricLoader;

@SuppressWarnings("unused")
public class TotemAccessory implements ModInitializer {
    @Override
    public void onInitialize() {
        CommonEvents.bootstrap();

        ResourceManagerHelper.registerBuiltinResourcePack(
                TotemAccessoryCommon.PACK_ID,
                FabricLoader.getInstance().getModContainer(TotemAccessoryCommon.MODID).orElseThrow(),
                ResourcePackActivationType.NORMAL
        );
    }
}
