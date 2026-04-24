package com.swacky.totem_accessory.common;

import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

import java.util.ArrayList;

public class TotemAccessoryCommon {
    public static final String MODID = "totem_accessory";
    public static final Identifier PACK_ID = id("totem_type");
    public static final ArrayList<Item> BOUND_ITEMS = new ArrayList<>();

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }
}
