package io.github.gfaraujosousa.as7tech.common.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.gfaraujosousa.as7tech.registry.AS7RecipeSerializers;
import io.github.gfaraujosousa.as7tech.registry.AS7RecipeTypes;
import java.util.List;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

public record AlloyRecipe(String group, List<Ingredient> ingredients, ItemStack result, int processingTime, int energyPerTick) implements Recipe<MachineRecipeInput> {
    @Override
    public boolean matches(MachineRecipeInput input, Level level) {
        if (this.ingredients.size() > input.size()) {
            return false;
        }

        for (int ingredientIndex = 0; ingredientIndex < this.ingredients.size(); ingredientIndex++) {
            if (!this.ingredients.get(ingredientIndex).test(input.getItem(ingredientIndex))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public ItemStack assemble(MachineRecipeInput input, HolderLookup.Provider registries) {
        return this.result.copy();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        return this.result;
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        NonNullList<Ingredient> copiedIngredients = NonNullList.create();
        copiedIngredients.addAll(this.ingredients);
        return copiedIngredients;
    }

    @Override
    public String getGroup() {
        return this.group;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return AS7RecipeSerializers.ALLOYING.get();
    }

    @Override
    public RecipeType<?> getType() {
        return AS7RecipeTypes.ALLOYING.get();
    }

    public int processingTimeOrDefault(int defaultProcessingTime) {
        return this.processingTime > 0 ? this.processingTime : defaultProcessingTime;
    }

    public int energyPerTickOrDefault(int defaultEnergyPerTick) {
        return this.energyPerTick > 0 ? this.energyPerTick : defaultEnergyPerTick;
    }

    public static final class Serializer implements RecipeSerializer<AlloyRecipe> {
        private final MapCodec<AlloyRecipe> codec = RecordCodecBuilder.mapCodec(instance -> instance.group(
                Codec.STRING.optionalFieldOf("group", "").forGetter(AlloyRecipe::group),
                Ingredient.LIST_CODEC_NONEMPTY.fieldOf("ingredients").forGetter(AlloyRecipe::ingredients),
                ItemStack.STRICT_CODEC.fieldOf("result").forGetter(AlloyRecipe::result),
                Codec.INT.optionalFieldOf("processing_time", 0).forGetter(AlloyRecipe::processingTime),
                Codec.INT.optionalFieldOf("energy_per_tick", 0).forGetter(AlloyRecipe::energyPerTick))
                .apply(instance, AlloyRecipe::new));

        private final StreamCodec<RegistryFriendlyByteBuf, List<Ingredient>> ingredientListStreamCodec = Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list());
        private final StreamCodec<RegistryFriendlyByteBuf, AlloyRecipe> streamCodec = StreamCodec.composite(
                ByteBufCodecs.STRING_UTF8,
                AlloyRecipe::group,
                this.ingredientListStreamCodec,
                AlloyRecipe::ingredients,
                ItemStack.STREAM_CODEC,
                AlloyRecipe::result,
                ByteBufCodecs.VAR_INT,
                AlloyRecipe::processingTime,
                ByteBufCodecs.VAR_INT,
                AlloyRecipe::energyPerTick,
                AlloyRecipe::new);

        @Override
        public MapCodec<AlloyRecipe> codec() {
            return this.codec;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, AlloyRecipe> streamCodec() {
            return this.streamCodec;
        }
    }
}
