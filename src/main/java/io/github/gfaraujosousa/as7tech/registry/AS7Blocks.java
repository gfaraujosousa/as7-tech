package io.github.gfaraujosousa.as7tech.registry;

import io.github.gfaraujosousa.as7tech.AS7Tech;
import io.github.gfaraujosousa.as7tech.common.block.AlloySmelterBlock;
import io.github.gfaraujosousa.as7tech.common.block.BasicEnergyCableBlock;
import io.github.gfaraujosousa.as7tech.common.block.BasicEnergyCellBlock;
import io.github.gfaraujosousa.as7tech.common.block.BasicGeneratorBlock;
import io.github.gfaraujosousa.as7tech.common.block.CrusherBlock;
import io.github.gfaraujosousa.as7tech.common.block.ElectricFurnaceBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class AS7Blocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(AS7Tech.MOD_ID);

    public static final DeferredBlock<Block> OSMIUM_ORE = BLOCKS.registerSimpleBlock("osmium_ore", oreProperties(Blocks.STONE, 3.0F));
    public static final DeferredBlock<Block> DEEPSLATE_OSMIUM_ORE = BLOCKS.registerSimpleBlock("deepslate_osmium_ore", oreProperties(Blocks.DEEPSLATE, 4.5F));
    public static final DeferredBlock<Block> OSMIUM_BLOCK = BLOCKS.registerSimpleBlock("osmium_block", metalProperties(MapColor.COLOR_PURPLE, 5.0F, 6.0F));

    public static final DeferredBlock<BasicEnergyCellBlock> BASIC_ENERGY_CELL = BLOCKS.registerBlock("basic_energy_cell", BasicEnergyCellBlock::new, machineProperties());
    public static final DeferredBlock<BasicGeneratorBlock> BASIC_GENERATOR = BLOCKS.registerBlock("basic_generator", BasicGeneratorBlock::new, machineProperties());
    public static final DeferredBlock<CrusherBlock> CRUSHER = BLOCKS.registerBlock("crusher", CrusherBlock::new, machineProperties());
    public static final DeferredBlock<ElectricFurnaceBlock> ELECTRIC_FURNACE = BLOCKS.registerBlock("electric_furnace", ElectricFurnaceBlock::new, machineProperties());
    public static final DeferredBlock<AlloySmelterBlock> ALLOY_SMELTER = BLOCKS.registerBlock("alloy_smelter", AlloySmelterBlock::new, machineProperties());
    public static final DeferredBlock<BasicEnergyCableBlock> BASIC_ENERGY_CABLE = BLOCKS.registerBlock("basic_energy_cable", BasicEnergyCableBlock::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(1.2F, 3.0F).sound(SoundType.METAL).noOcclusion());

    public static void register(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
    }

    private static BlockBehaviour.Properties oreProperties(Block baseBlock, float strength) {
        return BlockBehaviour.Properties.ofFullCopy(baseBlock)
                .requiresCorrectToolForDrops()
                .strength(strength, 3.0F);
    }

    private static BlockBehaviour.Properties machineProperties() {
        return metalProperties(MapColor.COLOR_BLACK, 4.0F, 8.0F).requiresCorrectToolForDrops();
    }

    private static BlockBehaviour.Properties metalProperties(MapColor mapColor, float destroyTime, float explosionResistance) {
        return BlockBehaviour.Properties.of()
                .mapColor(mapColor)
                .strength(destroyTime, explosionResistance)
                .sound(SoundType.METAL);
    }

    private AS7Blocks() {
    }
}
