package io.github.gfaraujosousa.as7tech.registry;

import io.github.gfaraujosousa.as7tech.AS7Tech;
import io.github.gfaraujosousa.as7tech.common.menu.AlloySmelterMenu;
import io.github.gfaraujosousa.as7tech.common.menu.BasicEnergyCellMenu;
import io.github.gfaraujosousa.as7tech.common.menu.BasicGeneratorMenu;
import io.github.gfaraujosousa.as7tech.common.menu.CrusherMenu;
import io.github.gfaraujosousa.as7tech.common.menu.ElectricFurnaceMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class AS7Menus {
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, AS7Tech.MOD_ID);

    public static final DeferredHolder<MenuType<?>, MenuType<BasicEnergyCellMenu>> BASIC_ENERGY_CELL = MENUS.register("basic_energy_cell",
            () -> IMenuTypeExtension.create(BasicEnergyCellMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<BasicGeneratorMenu>> BASIC_GENERATOR = MENUS.register("basic_generator",
            () -> IMenuTypeExtension.create(BasicGeneratorMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<CrusherMenu>> CRUSHER = MENUS.register("crusher",
            () -> IMenuTypeExtension.create(CrusherMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<ElectricFurnaceMenu>> ELECTRIC_FURNACE = MENUS.register("electric_furnace",
            () -> IMenuTypeExtension.create(ElectricFurnaceMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<AlloySmelterMenu>> ALLOY_SMELTER = MENUS.register("alloy_smelter",
            () -> IMenuTypeExtension.create(AlloySmelterMenu::new));

    public static void register(IEventBus modEventBus) {
        MENUS.register(modEventBus);
    }

    private AS7Menus() {
    }
}
