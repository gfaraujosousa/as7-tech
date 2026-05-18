package io.github.gfaraujosousa.as7tech.registry;

import io.github.gfaraujosousa.as7tech.AS7Tech;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class AS7Items {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AS7Tech.MOD_ID);

    public static final DeferredItem<BlockItem> OSMIUM_ORE = ITEMS.registerSimpleBlockItem("osmium_ore", AS7Blocks.OSMIUM_ORE);
    public static final DeferredItem<BlockItem> DEEPSLATE_OSMIUM_ORE = ITEMS.registerSimpleBlockItem("deepslate_osmium_ore", AS7Blocks.DEEPSLATE_OSMIUM_ORE);
    public static final DeferredItem<BlockItem> OSMIUM_BLOCK = ITEMS.registerSimpleBlockItem("osmium_block", AS7Blocks.OSMIUM_BLOCK);
    public static final DeferredItem<BlockItem> BASIC_ENERGY_CELL = ITEMS.registerSimpleBlockItem("basic_energy_cell", AS7Blocks.BASIC_ENERGY_CELL);
    public static final DeferredItem<BlockItem> BASIC_GENERATOR = ITEMS.registerSimpleBlockItem("basic_generator", AS7Blocks.BASIC_GENERATOR);
    public static final DeferredItem<BlockItem> CRUSHER = ITEMS.registerSimpleBlockItem("crusher", AS7Blocks.CRUSHER);
    public static final DeferredItem<BlockItem> ELECTRIC_FURNACE = ITEMS.registerSimpleBlockItem("electric_furnace", AS7Blocks.ELECTRIC_FURNACE);
    public static final DeferredItem<BlockItem> ALLOY_SMELTER = ITEMS.registerSimpleBlockItem("alloy_smelter", AS7Blocks.ALLOY_SMELTER);
    public static final DeferredItem<BlockItem> BASIC_ENERGY_CABLE = ITEMS.registerSimpleBlockItem("basic_energy_cable", AS7Blocks.BASIC_ENERGY_CABLE);

    public static final DeferredItem<Item> RAW_OSMIUM = ITEMS.registerSimpleItem("raw_osmium");
    public static final DeferredItem<Item> OSMIUM_INGOT = ITEMS.registerSimpleItem("osmium_ingot");
    public static final DeferredItem<Item> OSMIUM_NUGGET = ITEMS.registerSimpleItem("osmium_nugget");
    public static final DeferredItem<Item> OSMIUM_DUST = ITEMS.registerSimpleItem("osmium_dust");
    public static final DeferredItem<Item> OSMIUM_PLATE = ITEMS.registerSimpleItem("osmium_plate");
    public static final DeferredItem<Item> OSMIUM_ROD = ITEMS.registerSimpleItem("osmium_rod");
    public static final DeferredItem<Item> OSMIUM_GEAR = ITEMS.registerSimpleItem("osmium_gear");

    public static final DeferredItem<Item> BASIC_CIRCUIT = ITEMS.registerSimpleItem("basic_circuit");
    public static final DeferredItem<Item> MACHINE_FRAME = ITEMS.registerSimpleItem("machine_frame");
    public static final DeferredItem<Item> ENERGY_CORE = ITEMS.registerSimpleItem("energy_core");
    public static final DeferredItem<Item> MIXED_ALLOY_BLEND = ITEMS.registerSimpleItem("mixed_alloy_blend");
    public static final DeferredItem<Item> BASIC_ALLOY_INGOT = ITEMS.registerSimpleItem("basic_alloy_ingot");

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }

    private AS7Items() {
    }
}
