package io.github.gfaraujosousa.as7tech.data;

import io.github.gfaraujosousa.as7tech.registry.AS7Blocks;
import io.github.gfaraujosousa.as7tech.registry.AS7Items;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.neoforge.registries.DeferredHolder;

public final class AS7LootTableProvider {
    public static LootTableProvider create(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        return new LootTableProvider(output, Set.of(), List.of(new LootTableProvider.SubProviderEntry(AS7BlockLoot::new, LootContextParamSets.BLOCK)), registries);
    }

    private static final class AS7BlockLoot extends BlockLootSubProvider {
        private AS7BlockLoot(HolderLookup.Provider registries) {
            super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
        }

        @Override
        protected void generate() {
            add(AS7Blocks.OSMIUM_ORE.get(), block -> createOreDrop(block, AS7Items.RAW_OSMIUM.get()));
            add(AS7Blocks.DEEPSLATE_OSMIUM_ORE.get(), block -> createOreDrop(block, AS7Items.RAW_OSMIUM.get()));
            dropSelf(AS7Blocks.OSMIUM_BLOCK.get());
            dropSelf(AS7Blocks.BASIC_ENERGY_CELL.get());
            dropSelf(AS7Blocks.BASIC_GENERATOR.get());
            dropSelf(AS7Blocks.CRUSHER.get());
            dropSelf(AS7Blocks.ELECTRIC_FURNACE.get());
            dropSelf(AS7Blocks.ALLOY_SMELTER.get());
            dropSelf(AS7Blocks.BASIC_ENERGY_CABLE.get());
        }

        @Override
        protected Iterable<Block> getKnownBlocks() {
            return AS7Blocks.BLOCKS.getEntries().stream().map(holder -> (Block) holder.get())::iterator;
        }
    }

    private AS7LootTableProvider() {
    }
}
