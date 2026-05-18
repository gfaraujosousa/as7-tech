package io.github.gfaraujosousa.as7tech.data;

import io.github.gfaraujosousa.as7tech.AS7Tech;
import io.github.gfaraujosousa.as7tech.registry.AS7Items;
import net.minecraft.data.PackOutput;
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
        generated(AS7Items.RAW_OSMIUM);
        generated(AS7Items.OSMIUM_INGOT);
        generated(AS7Items.OSMIUM_NUGGET);
        generated(AS7Items.OSMIUM_DUST);
        generated(AS7Items.OSMIUM_PLATE);
        generated(AS7Items.OSMIUM_ROD);
        generated(AS7Items.OSMIUM_GEAR);
        generated(AS7Items.BASIC_CIRCUIT);
        generated(AS7Items.MACHINE_FRAME);
        generated(AS7Items.ENERGY_CORE);
        generated(AS7Items.MIXED_ALLOY_BLEND);
        generated(AS7Items.BASIC_ALLOY_INGOT);
    }

    private void generated(DeferredItem<? extends Item> item) {
        getBuilder(item.getId().getPath())
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0", modLoc("item/" + item.getId().getPath()));
    }
}
