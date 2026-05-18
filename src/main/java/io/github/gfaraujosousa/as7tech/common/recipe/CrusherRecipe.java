package io.github.gfaraujosousa.as7tech.common.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.gfaraujosousa.as7tech.registry.AS7RecipeSerializers;
import io.github.gfaraujosousa.as7tech.registry.AS7RecipeTypes;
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
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;

public record CrusherRecipe(String group, Ingredient ingredient, ItemStack result, int processingTime, int energyPerTick) implements Recipe<SingleRecipeInput> {
    @Override
    public boolean matches(SingleRecipeInput input, Level level) {
        return this.ingredient.test(input.item());
    }

    @Override
    public ItemStack assemble(SingleRecipeInput input, HolderLookup.Provider registries) {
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
        NonNullList<Ingredient> ingredients = NonNullList.create();
        ingredients.add(this.ingredient);
        return ingredients;
    }

    @Override
    public String getGroup() {
        return this.group;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return AS7RecipeSerializers.CRUSHING.get();
    }

    @Override
    public RecipeType<?> getType() {
        return AS7RecipeTypes.CRUSHING.get();
    }

    public int processingTimeOrDefault(int defaultProcessingTime) {
        return this.processingTime > 0 ? this.processingTime : defaultProcessingTime;
    }

    public int energyPerTickOrDefault(int defaultEnergyPerTick) {
        return this.energyPerTick > 0 ? this.energyPerTick : defaultEnergyPerTick;
    }

    public static final class Serializer implements RecipeSerializer<CrusherRecipe> {
        private final MapCodec<CrusherRecipe> codec = RecordCodecBuilder.mapCodec(instance -> instance.group(
                Codec.STRING.optionalFieldOf("group", "").forGetter(CrusherRecipe::group),
                Ingredient.CODEC_NONEMPTY.fieldOf("ingredient").forGetter(CrusherRecipe::ingredient),
                ItemStack.STRICT_CODEC.fieldOf("result").forGetter(CrusherRecipe::result),
                Codec.INT.optionalFieldOf("processing_time", 0).forGetter(CrusherRecipe::processingTime),
                Codec.INT.optionalFieldOf("energy_per_tick", 0).forGetter(CrusherRecipe::energyPerTick))
                .apply(instance, CrusherRecipe::new));

        private final StreamCodec<RegistryFriendlyByteBuf, CrusherRecipe> streamCodec = StreamCodec.composite(
                ByteBufCodecs.STRING_UTF8,
                CrusherRecipe::group,
                Ingredient.CONTENTS_STREAM_CODEC,
                CrusherRecipe::ingredient,
                ItemStack.STREAM_CODEC,
                CrusherRecipe::result,
                ByteBufCodecs.VAR_INT,
                CrusherRecipe::processingTime,
                ByteBufCodecs.VAR_INT,
                CrusherRecipe::energyPerTick,
                CrusherRecipe::new);

        @Override
        public MapCodec<CrusherRecipe> codec() {
            return this.codec;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, CrusherRecipe> streamCodec() {
            return this.streamCodec;
        }
    }
}
