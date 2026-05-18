package io.github.gfaraujosousa.as7tech.registry;

import io.github.gfaraujosousa.as7tech.AS7Tech;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class AS7CreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AS7Tech.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> AS7_TECH = CREATIVE_TABS.register("as7_tech", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.as7_tech"))
            .icon(() -> AS7Items.OSMIUM_INGOT.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(AS7Items.RAW_OSMIUM.get());
                output.accept(AS7Items.OSMIUM_INGOT.get());
                output.accept(AS7Items.OSMIUM_NUGGET.get());
                output.accept(AS7Items.OSMIUM_DUST.get());
                output.accept(AS7Items.OSMIUM_PLATE.get());
                output.accept(AS7Items.OSMIUM_ROD.get());
                output.accept(AS7Items.OSMIUM_GEAR.get());
                output.accept(AS7Items.BASIC_CIRCUIT.get());
                output.accept(AS7Items.MACHINE_FRAME.get());
                output.accept(AS7Items.ENERGY_CORE.get());
                output.accept(AS7Items.MIXED_ALLOY_BLEND.get());
                output.accept(AS7Items.BASIC_ALLOY_INGOT.get());
                output.accept(AS7Items.OSMIUM_ORE.get());
                output.accept(AS7Items.DEEPSLATE_OSMIUM_ORE.get());
                output.accept(AS7Items.OSMIUM_BLOCK.get());
                output.accept(AS7Items.BASIC_ENERGY_CELL.get());
                output.accept(AS7Items.BASIC_GENERATOR.get());
                output.accept(AS7Items.CRUSHER.get());
                output.accept(AS7Items.ELECTRIC_FURNACE.get());
                output.accept(AS7Items.ALLOY_SMELTER.get());
                output.accept(AS7Items.BASIC_ENERGY_CABLE.get());
            })
            .build());

    public static void register(IEventBus modEventBus) {
        CREATIVE_TABS.register(modEventBus);
    }

    private AS7CreativeTabs() {
    }
}
