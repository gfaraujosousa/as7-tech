package io.github.gfaraujosousa.as7tech;

import com.mojang.logging.LogUtils;
import io.github.gfaraujosousa.as7tech.common.config.AS7Config;
import io.github.gfaraujosousa.as7tech.data.AS7DataGenerators;
import io.github.gfaraujosousa.as7tech.registry.AS7BlockEntities;
import io.github.gfaraujosousa.as7tech.registry.AS7Blocks;
import io.github.gfaraujosousa.as7tech.registry.AS7Capabilities;
import io.github.gfaraujosousa.as7tech.registry.AS7CreativeTabs;
import io.github.gfaraujosousa.as7tech.registry.AS7Items;
import io.github.gfaraujosousa.as7tech.registry.AS7Menus;
import io.github.gfaraujosousa.as7tech.registry.AS7RecipeSerializers;
import io.github.gfaraujosousa.as7tech.registry.AS7RecipeTypes;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.slf4j.Logger;

@Mod(AS7Tech.MOD_ID)
public final class AS7Tech {
    public static final String MOD_ID = "as7_tech";
    public static final String MOD_NAME = "AS7 Tech";
    public static final Logger LOGGER = LogUtils.getLogger();

    public AS7Tech(IEventBus modEventBus, ModContainer modContainer) {
        AS7Blocks.register(modEventBus);
        AS7Items.register(modEventBus);
        AS7BlockEntities.register(modEventBus);
        AS7Menus.register(modEventBus);
        AS7RecipeTypes.register(modEventBus);
        AS7RecipeSerializers.register(modEventBus);
        AS7CreativeTabs.register(modEventBus);

        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(AS7Capabilities::register);
        modEventBus.addListener(AS7DataGenerators::gatherData);

        modContainer.registerConfig(ModConfig.Type.COMMON, AS7Config.SPEC);
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("{} common setup complete", MOD_NAME);
    }
}
