package com.swacky.totem_accessory.datagen;

import com.swacky.ohmega.common.init.OhmegaTags;
import com.swacky.totem_accessory.common.TotemAccessoryCommon;
import com.swacky.totem_accessory.datagen.client.TotemAccessoryEnUsProvider;
import com.swacky.totem_accessory.datagen.client.TotemAccessoryTagProvider;
import com.swacky.totem_accessory.datagen.server.TotemAccessoryTypeProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;

import net.minecraft.world.item.Items;
import org.jspecify.annotations.NonNull;

@SuppressWarnings("unused")
public class TotemAccessoryDataGeneration implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(@NonNull FabricDataGenerator generator) {
        FabricDataGenerator.Pack pack = generator.createPack();

        pack.addProvider(TotemAccessoryEnUsProvider::new);
        pack.addProvider((FabricDataGenerator.Pack.Factory<TotemAccessoryTypeProvider>) TotemAccessoryTypeProvider::new);
        pack.addProvider(TotemAccessoryTagProvider::new);

        generator.createBuiltinResourcePack(TotemAccessoryCommon.PACK_ID).addProvider((output, lookupProvider) ->
                new FabricTagProvider.ItemTagProvider(output, lookupProvider) {
                    @SuppressWarnings("deprecation")
                    @Override
                    protected void addTags(HolderLookup.@NonNull Provider lookupProvider) {
                        builder(OhmegaTags.get(TotemAccessoryCommon.id("totem"))).add(Items.TOTEM_OF_UNDYING.builtInRegistryHolder().key());
                    }
                }
        );
    }
}
