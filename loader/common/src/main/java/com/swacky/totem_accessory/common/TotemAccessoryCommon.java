package com.swacky.totem_accessory.common;

import net.minecraft.resources.Identifier;

public class TotemAccessoryCommon {
    public static final String MODID = "totem_accessory";
    public static final Identifier PACK_ID = TotemAccessoryCommon.id("totem_type");

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }
}
