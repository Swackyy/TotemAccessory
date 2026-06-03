package com.swacky.totem_accessory.common;

import com.swacky.totem_accessory.event.CommonEvents;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.FabricLoader;

@SuppressWarnings("unused")
public class TotemAccessoryMain implements ModInitializer {
    @Override
    public void onInitialize() {
        CommonEvents.bootstrap();

        ResourceLoader.registerBuiltinPack(
                TotemAccessoryCommon.PACK_ID,
                FabricLoader.getInstance().getModContainer(TotemAccessoryCommon.MODID).orElseThrow(),
                PackActivationType.NORMAL
        );
    }
}
