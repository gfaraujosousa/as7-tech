package io.github.gfaraujosousa.as7tech.registry;

import io.github.gfaraujosousa.as7tech.AS7Tech;
import io.github.gfaraujosousa.as7tech.common.recipe.AlloyRecipe;
import io.github.gfaraujosousa.as7tech.common.recipe.CrusherRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class AS7RecipeTypes {
    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES = DeferredRegister.create(Registries.RECIPE_TYPE, AS7Tech.MOD_ID);

    public static final DeferredHolder<RecipeType<?>, RecipeType<CrusherRecipe>> CRUSHING = RECIPE_TYPES.register("crushing",
            () -> RecipeType.simple(AS7Tech.id("crushing")));
    public static final DeferredHolder<RecipeType<?>, RecipeType<AlloyRecipe>> ALLOYING = RECIPE_TYPES.register("alloying",
            () -> RecipeType.simple(AS7Tech.id("alloying")));

    public static void register(IEventBus modEventBus) {
        RECIPE_TYPES.register(modEventBus);
    }

    private AS7RecipeTypes() {
    }
}
