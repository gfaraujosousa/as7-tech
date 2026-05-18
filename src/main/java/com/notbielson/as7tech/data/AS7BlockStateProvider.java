package com.notbielson.as7tech.data;

import com.notbielson.as7tech.AS7Tech;
import com.notbielson.as7tech.registry.AS7Blocks;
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
        simpleBlockWithItem(AS7Blocks.OSMIUM_ORE.get(), models().cubeAll("osmium_ore", mcLoc("block/stone")));
        simpleBlockWithItem(AS7Blocks.DEEPSLATE_OSMIUM_ORE.get(), models().cubeAll("deepslate_osmium_ore", mcLoc("block/deepslate")));
        simpleBlockWithItem(AS7Blocks.OSMIUM_BLOCK.get(), models().cubeAll("osmium_block", mcLoc("block/purple_concrete")));

        ModelFile machineModel = models().cubeAll("machine_casing_black", mcLoc("block/black_concrete"));
        simpleBlockWithItem(AS7Blocks.BASIC_ENERGY_CELL.get(), machineModel);
        simpleBlockWithItem(AS7Blocks.BASIC_GENERATOR.get(), machineModel);
        simpleBlockWithItem(AS7Blocks.CRUSHER.get(), machineModel);
        simpleBlockWithItem(AS7Blocks.ELECTRIC_FURNACE.get(), machineModel);
        simpleBlockWithItem(AS7Blocks.ALLOY_SMELTER.get(), machineModel);
        simpleBlockWithItem(AS7Blocks.BASIC_ENERGY_CABLE.get(), models().cubeAll("basic_energy_cable", mcLoc("block/lime_concrete")));
    }
}
