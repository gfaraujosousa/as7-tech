package io.github.gfaraujosousa.as7tech.data;

import io.github.gfaraujosousa.as7tech.AS7Tech;
import io.github.gfaraujosousa.as7tech.common.tag.AS7Tags;
import io.github.gfaraujosousa.as7tech.registry.AS7Blocks;
import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class AS7BlockTagProvider extends BlockTagsProvider {
    public AS7BlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, AS7Tech.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(AS7Tags.Blocks.ORES_OSMIUM).add(AS7Blocks.OSMIUM_ORE.get(), AS7Blocks.DEEPSLATE_OSMIUM_ORE.get());
        tag(AS7Tags.Blocks.STORAGE_BLOCKS_OSMIUM).add(AS7Blocks.OSMIUM_BLOCK.get());

        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
                AS7Blocks.OSMIUM_ORE.get(),
                AS7Blocks.DEEPSLATE_OSMIUM_ORE.get(),
                AS7Blocks.OSMIUM_BLOCK.get(),
                AS7Blocks.BASIC_ENERGY_CELL.get(),
                AS7Blocks.BASIC_GENERATOR.get(),
                AS7Blocks.CRUSHER.get(),
                AS7Blocks.ELECTRIC_FURNACE.get(),
                AS7Blocks.ALLOY_SMELTER.get(),
                AS7Blocks.BASIC_ENERGY_CABLE.get());
        tag(BlockTags.NEEDS_IRON_TOOL).add(
                AS7Blocks.OSMIUM_ORE.get(),
                AS7Blocks.DEEPSLATE_OSMIUM_ORE.get(),
                AS7Blocks.OSMIUM_BLOCK.get());
    }
}
