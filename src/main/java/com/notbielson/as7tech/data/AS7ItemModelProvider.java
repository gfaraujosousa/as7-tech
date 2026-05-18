package com.notbielson.as7tech.data;

import com.notbielson.as7tech.AS7Tech;
import com.notbielson.as7tech.registry.AS7Items;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredItem;

public class AS7ItemModelProvider extends ItemModelProvider {
    public AS7ItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, AS7Tech.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        generated(AS7Items.RAW_OSMIUM, "item/raw_iron");
        generated(AS7Items.OSMIUM_INGOT, "item/iron_ingot");
        generated(AS7Items.OSMIUM_NUGGET, "item/iron_nugget");
        generated(AS7Items.OSMIUM_DUST, "item/sugar");
        generated(AS7Items.OSMIUM_PLATE, "item/iron_ingot");
        generated(AS7Items.OSMIUM_ROD, "item/blaze_rod");
        generated(AS7Items.OSMIUM_GEAR, "item/iron_ingot");
        generated(AS7Items.BASIC_CIRCUIT, "item/emerald");
        generated(AS7Items.MACHINE_FRAME, "item/iron_ingot");
        generated(AS7Items.ENERGY_CORE, "item/ender_pearl");
        generated(AS7Items.MIXED_ALLOY_BLEND, "item/gunpowder");
        generated(AS7Items.BASIC_ALLOY_INGOT, "item/copper_ingot");
    }

    private void generated(DeferredItem<? extends Item> item, String vanillaTexture) {
        getBuilder(item.getId().getPath())
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0", ResourceLocation.withDefaultNamespace(vanillaTexture));
    }
}
