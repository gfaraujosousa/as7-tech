package io.github.gfaraujosousa.as7tech.data;

import io.github.gfaraujosousa.as7tech.AS7Tech;
import io.github.gfaraujosousa.as7tech.registry.AS7Blocks;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class AS7BlockStateProvider extends BlockStateProvider {
    public AS7BlockStateProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, AS7Tech.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        simpleBlockWithItem(AS7Blocks.OSMIUM_ORE.get(), modCube("osmium_ore"));
        simpleBlockWithItem(AS7Blocks.DEEPSLATE_OSMIUM_ORE.get(), modCube("deepslate_osmium_ore"));
        simpleBlockWithItem(AS7Blocks.OSMIUM_BLOCK.get(), modCube("osmium_block"));

        simpleBlockWithItem(AS7Blocks.BASIC_ENERGY_CELL.get(), modCube("basic_energy_cell"));
        simpleBlockWithItem(AS7Blocks.BASIC_GENERATOR.get(), modCube("basic_generator"));
        simpleBlockWithItem(AS7Blocks.CRUSHER.get(), modCube("crusher"));
        simpleBlockWithItem(AS7Blocks.ELECTRIC_FURNACE.get(), modCube("electric_furnace"));
        simpleBlockWithItem(AS7Blocks.ALLOY_SMELTER.get(), modCube("alloy_smelter"));
        simpleBlockWithItem(AS7Blocks.BASIC_ENERGY_CABLE.get(), modCube("basic_energy_cable"));
    }

    private ModelFile modCube(String blockName) {
        return models().cubeAll(blockName, modLoc("block/" + blockName));
    }
}
