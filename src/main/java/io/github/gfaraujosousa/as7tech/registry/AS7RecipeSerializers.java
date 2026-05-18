package io.github.gfaraujosousa.as7tech.registry;

import io.github.gfaraujosousa.as7tech.AS7Tech;
import io.github.gfaraujosousa.as7tech.common.recipe.AlloyRecipe;
import io.github.gfaraujosousa.as7tech.common.recipe.CrusherRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class AS7RecipeSerializers {
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS = DeferredRegister.create(Registries.RECIPE_SERIALIZER, AS7Tech.MOD_ID);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<CrusherRecipe>> CRUSHING = RECIPE_SERIALIZERS.register("crushing", CrusherRecipe.Serializer::new);
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<AlloyRecipe>> ALLOYING = RECIPE_SERIALIZERS.register("alloying", AlloyRecipe.Serializer::new);

    public static void register(IEventBus modEventBus) {
        RECIPE_SERIALIZERS.register(modEventBus);
    }

    private AS7RecipeSerializers() {
    }
}
