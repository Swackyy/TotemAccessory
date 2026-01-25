package com.swacky.totem_accessory.datagen.client;

import com.swacky.ohmega.api.datagen.client.OhmegaLangHelper;
import com.swacky.totem_accessory.common.TotemAccessoryCommon;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class TotemAccessoryEnUsProvider extends FabricLanguageProvider {
    public TotemAccessoryEnUsProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, "en_us", lookupProvider);
    }

    @Override
    public void generateTranslations(HolderLookup.@NonNull Provider lookupProvider, @NonNull TranslationBuilder builder) {
        builder.add("dataPack." + TotemAccessoryCommon.MODID + ".description", "Mod resources for Totem Accessory");

        builder.add("dataPack.totem_type.name", "Totem Accessory Type");
        builder.add("dataPack.totem_type.description", "Changes the Totem of Undying to use a dedicated accessory type");

        OhmegaLangHelper helper = new OhmegaLangHelper(builder::add, TotemAccessoryCommon.MODID);

        helper.addType("totem", "Totem");
    }
}
