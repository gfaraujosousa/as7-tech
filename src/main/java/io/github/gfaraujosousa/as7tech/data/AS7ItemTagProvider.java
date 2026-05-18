package io.github.gfaraujosousa.as7tech.data;

import io.github.gfaraujosousa.as7tech.AS7Tech;
import io.github.gfaraujosousa.as7tech.common.tag.AS7Tags;
import io.github.gfaraujosousa.as7tech.registry.AS7Items;
import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class AS7ItemTagProvider extends ItemTagsProvider {
    public AS7ItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
            CompletableFuture<TagsProvider.TagLookup<Block>> blockTags, ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, AS7Tech.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        copy(AS7Tags.Blocks.ORES_OSMIUM, AS7Tags.Items.ORES_OSMIUM);
        copy(AS7Tags.Blocks.STORAGE_BLOCKS_OSMIUM, AS7Tags.Items.STORAGE_BLOCKS_OSMIUM);

        tag(AS7Tags.Items.INGOTS_OSMIUM).add(AS7Items.OSMIUM_INGOT.get());
        tag(AS7Tags.Items.NUGGETS_OSMIUM).add(AS7Items.OSMIUM_NUGGET.get());
        tag(AS7Tags.Items.DUSTS_OSMIUM).add(AS7Items.OSMIUM_DUST.get());
        tag(AS7Tags.Items.PLATES_OSMIUM).add(AS7Items.OSMIUM_PLATE.get());
        tag(AS7Tags.Items.RAW_MATERIALS_OSMIUM).add(AS7Items.RAW_OSMIUM.get());
        tag(AS7Tags.Items.RODS_OSMIUM).add(AS7Items.OSMIUM_ROD.get());
        tag(AS7Tags.Items.GEARS_OSMIUM).add(AS7Items.OSMIUM_GEAR.get());
    }
}
