package io.github.gfaraujosousa.as7tech;

import io.github.gfaraujosousa.as7tech.client.screen.AlloySmelterScreen;
import io.github.gfaraujosousa.as7tech.client.screen.BasicEnergyCellScreen;
import io.github.gfaraujosousa.as7tech.client.screen.BasicGeneratorScreen;
import io.github.gfaraujosousa.as7tech.client.screen.CrusherScreen;
import io.github.gfaraujosousa.as7tech.client.screen.ElectricFurnaceScreen;
import io.github.gfaraujosousa.as7tech.registry.AS7Menus;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = AS7Tech.MOD_ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = AS7Tech.MOD_ID, value = Dist.CLIENT)
public final class AS7TechClient {
    public AS7TechClient(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(AS7Menus.BASIC_ENERGY_CELL.get(), BasicEnergyCellScreen::new);
        event.register(AS7Menus.BASIC_GENERATOR.get(), BasicGeneratorScreen::new);
        event.register(AS7Menus.CRUSHER.get(), CrusherScreen::new);
        event.register(AS7Menus.ELECTRIC_FURNACE.get(), ElectricFurnaceScreen::new);
        event.register(AS7Menus.ALLOY_SMELTER.get(), AlloySmelterScreen::new);
    }
}
