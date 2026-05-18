package io.github.gfaraujosousa.as7tech.data;

import io.github.gfaraujosousa.as7tech.AS7Tech;
import io.github.gfaraujosousa.as7tech.registry.AS7Blocks;
import io.github.gfaraujosousa.as7tech.registry.AS7Items;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class AS7LanguageProvider extends LanguageProvider {
    public AS7LanguageProvider(PackOutput output) {
        super(output, AS7Tech.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        add("itemGroup.as7_tech", "AS7 Tech");

        addBlock(AS7Blocks.OSMIUM_ORE, "Osmium Ore");
        addBlock(AS7Blocks.DEEPSLATE_OSMIUM_ORE, "Deepslate Osmium Ore");
        addBlock(AS7Blocks.OSMIUM_BLOCK, "Block of Osmium");
        addBlock(AS7Blocks.BASIC_ENERGY_CELL, "Basic Energy Cell");
        addBlock(AS7Blocks.BASIC_GENERATOR, "Basic Generator");
        addBlock(AS7Blocks.CRUSHER, "Crusher");
        addBlock(AS7Blocks.ELECTRIC_FURNACE, "Electric Furnace");
        addBlock(AS7Blocks.ALLOY_SMELTER, "Alloy Smelter");
        addBlock(AS7Blocks.BASIC_ENERGY_CABLE, "Basic Energy Cable");

        addItem(AS7Items.RAW_OSMIUM, "Raw Osmium");
        addItem(AS7Items.OSMIUM_INGOT, "Osmium Ingot");
        addItem(AS7Items.OSMIUM_NUGGET, "Osmium Nugget");
        addItem(AS7Items.OSMIUM_DUST, "Osmium Dust");
        addItem(AS7Items.OSMIUM_PLATE, "Osmium Plate");
        addItem(AS7Items.OSMIUM_ROD, "Osmium Rod");
        addItem(AS7Items.OSMIUM_GEAR, "Osmium Gear");
        addItem(AS7Items.BASIC_CIRCUIT, "Basic Circuit");
        addItem(AS7Items.MACHINE_FRAME, "Machine Frame");
        addItem(AS7Items.ENERGY_CORE, "Energy Core");
        addItem(AS7Items.MIXED_ALLOY_BLEND, "Mixed Alloy Blend");
        addItem(AS7Items.BASIC_ALLOY_INGOT, "Basic Alloy Ingot");

        add("as7_tech.configuration.title", "AS7 Tech Configs");
        add("as7_tech.configuration.section.as7_tech.common.toml", "AS7 Tech Configs");
        add("as7_tech.configuration.section.as7_tech.common.toml.title", "AS7 Tech Configs");
        add("as7_tech.configuration.generator", "Generator");
        add("as7_tech.configuration.energyStorage", "Energy Storage");
        add("as7_tech.configuration.crusher", "Crusher");
        add("as7_tech.configuration.electricFurnace", "Electric Furnace");
        add("as7_tech.configuration.alloyMachine", "Alloy Machine");
        add("as7_tech.configuration.cable", "Cable");
        add("as7_tech.configuration.oreGeneration", "Ore Generation");
    }
}
