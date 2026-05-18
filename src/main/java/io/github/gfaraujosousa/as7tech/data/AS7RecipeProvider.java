package io.github.gfaraujosousa.as7tech.data;

import io.github.gfaraujosousa.as7tech.AS7Tech;
import io.github.gfaraujosousa.as7tech.common.recipe.AlloyRecipe;
import io.github.gfaraujosousa.as7tech.common.recipe.CrusherRecipe;
import io.github.gfaraujosousa.as7tech.common.tag.AS7Tags;
import io.github.gfaraujosousa.as7tech.registry.AS7Blocks;
import io.github.gfaraujosousa.as7tech.registry.AS7Items;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.BlastingRecipe;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.minecraft.world.item.ItemStack;

public class AS7RecipeProvider extends RecipeProvider {
    public AS7RecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput, HolderLookup.Provider holderLookup) {
        materialRecipes(recipeOutput);
        componentRecipes(recipeOutput);
        machineRecipes(recipeOutput);
        customMachineRecipes(recipeOutput);
    }

    private static void materialRecipes(RecipeOutput recipeOutput) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AS7Items.OSMIUM_NUGGET.get(), 9)
                .requires(AS7Tags.Items.INGOTS_OSMIUM)
                .unlockedBy("has_osmium_ingot", has(AS7Tags.Items.INGOTS_OSMIUM))
                .save(recipeOutput, AS7Tech.id("osmium_nugget_from_ingot"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AS7Items.OSMIUM_INGOT.get())
                .define('N', AS7Tags.Items.NUGGETS_OSMIUM)
                .pattern("NNN")
                .pattern("NNN")
                .pattern("NNN")
                .unlockedBy("has_osmium_nugget", has(AS7Tags.Items.NUGGETS_OSMIUM))
                .save(recipeOutput, AS7Tech.id("osmium_ingot_from_nuggets"));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, AS7Blocks.OSMIUM_BLOCK.get())
                .define('I', AS7Tags.Items.INGOTS_OSMIUM)
                .pattern("III")
                .pattern("III")
                .pattern("III")
                .unlockedBy("has_osmium_ingot", has(AS7Tags.Items.INGOTS_OSMIUM))
                .save(recipeOutput, AS7Tech.id("osmium_block"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, AS7Items.OSMIUM_INGOT.get(), 9)
                .requires(AS7Tags.Items.STORAGE_BLOCKS_OSMIUM)
                .unlockedBy("has_osmium_block", has(AS7Tags.Items.STORAGE_BLOCKS_OSMIUM))
                .save(recipeOutput, AS7Tech.id("osmium_ingot_from_block"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AS7Items.OSMIUM_PLATE.get())
                .define('I', AS7Tags.Items.INGOTS_OSMIUM)
                .pattern("II")
                .unlockedBy("has_osmium_ingot", has(AS7Tags.Items.INGOTS_OSMIUM))
                .save(recipeOutput, AS7Tech.id("osmium_plate"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AS7Items.OSMIUM_ROD.get(), 2)
                .define('I', AS7Tags.Items.INGOTS_OSMIUM)
                .pattern("I")
                .pattern("I")
                .unlockedBy("has_osmium_ingot", has(AS7Tags.Items.INGOTS_OSMIUM))
                .save(recipeOutput, AS7Tech.id("osmium_rod"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AS7Items.OSMIUM_GEAR.get())
                .define('I', AS7Tags.Items.INGOTS_OSMIUM)
                .define('R', AS7Tags.Items.RODS_OSMIUM)
                .pattern(" I ")
                .pattern("IRI")
                .pattern(" I ")
                .unlockedBy("has_osmium_ingot", has(AS7Tags.Items.INGOTS_OSMIUM))
                .save(recipeOutput, AS7Tech.id("osmium_gear"));

        cooking(recipeOutput, RecipeSerializer.SMELTING_RECIPE, SmeltingRecipe::new, "smelting", AS7Items.OSMIUM_INGOT.get().getDefaultInstance(), 200);
        cooking(recipeOutput, RecipeSerializer.BLASTING_RECIPE, BlastingRecipe::new, "blasting", AS7Items.OSMIUM_INGOT.get().getDefaultInstance(), 100);
    }

    private static void componentRecipes(RecipeOutput recipeOutput) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AS7Items.BASIC_CIRCUIT.get())
                .define('R', Items.REDSTONE)
                .define('O', AS7Tags.Items.INGOTS_OSMIUM)
                .define('C', Items.COPPER_INGOT)
                .pattern("RCR")
                .pattern("OCO")
                .pattern("RCR")
                .unlockedBy("has_redstone", has(Items.REDSTONE))
                .save(recipeOutput, AS7Tech.id("basic_circuit"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AS7Items.MACHINE_FRAME.get())
                .define('P', AS7Tags.Items.PLATES_OSMIUM)
                .define('I', Items.IRON_INGOT)
                .define('C', AS7Items.BASIC_CIRCUIT.get())
                .pattern("PIP")
                .pattern("ICI")
                .pattern("PIP")
                .unlockedBy("has_basic_circuit", has(AS7Items.BASIC_CIRCUIT.get()))
                .save(recipeOutput, AS7Tech.id("machine_frame"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AS7Items.ENERGY_CORE.get())
                .define('R', Items.REDSTONE_BLOCK)
                .define('O', AS7Tags.Items.INGOTS_OSMIUM)
                .define('Q', Items.QUARTZ)
                .pattern("OQO")
                .pattern("QRQ")
                .pattern("OQO")
                .unlockedBy("has_redstone_block", has(Items.REDSTONE_BLOCK))
                .save(recipeOutput, AS7Tech.id("energy_core"));
    }

    private static void machineRecipes(RecipeOutput recipeOutput) {
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, AS7Blocks.BASIC_ENERGY_CELL.get())
                .define('F', AS7Items.MACHINE_FRAME.get())
                .define('E', AS7Items.ENERGY_CORE.get())
                .define('P', AS7Tags.Items.PLATES_OSMIUM)
                .pattern("PPP")
                .pattern("EFE")
                .pattern("PPP")
                .unlockedBy("has_energy_core", has(AS7Items.ENERGY_CORE.get()))
                .save(recipeOutput, AS7Tech.id("basic_energy_cell"));

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, AS7Blocks.BASIC_GENERATOR.get())
                .define('F', AS7Items.MACHINE_FRAME.get())
                .define('C', AS7Items.BASIC_CIRCUIT.get())
                .define('E', AS7Items.ENERGY_CORE.get())
                .define('N', Items.FURNACE)
                .pattern(" C ")
                .pattern("EFE")
                .pattern(" N ")
                .unlockedBy("has_machine_frame", has(AS7Items.MACHINE_FRAME.get()))
                .save(recipeOutput, AS7Tech.id("basic_generator"));

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, AS7Blocks.CRUSHER.get())
                .define('F', AS7Items.MACHINE_FRAME.get())
                .define('C', AS7Items.BASIC_CIRCUIT.get())
                .define('G', AS7Tags.Items.GEARS_OSMIUM)
                .define('P', AS7Tags.Items.PLATES_OSMIUM)
                .pattern("PGP")
                .pattern("CFC")
                .pattern("PGP")
                .unlockedBy("has_machine_frame", has(AS7Items.MACHINE_FRAME.get()))
                .save(recipeOutput, AS7Tech.id("crusher"));

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, AS7Blocks.ELECTRIC_FURNACE.get())
                .define('F', AS7Items.MACHINE_FRAME.get())
                .define('C', AS7Items.BASIC_CIRCUIT.get())
                .define('E', AS7Items.ENERGY_CORE.get())
                .define('N', Items.FURNACE)
                .pattern(" C ")
                .pattern("EFE")
                .pattern(" N ")
                .unlockedBy("has_machine_frame", has(AS7Items.MACHINE_FRAME.get()))
                .save(recipeOutput, AS7Tech.id("electric_furnace"));

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, AS7Blocks.ALLOY_SMELTER.get())
                .define('F', AS7Items.MACHINE_FRAME.get())
                .define('C', AS7Items.BASIC_CIRCUIT.get())
                .define('E', AS7Items.ENERGY_CORE.get())
                .define('B', Items.BLAST_FURNACE)
                .pattern("CEC")
                .pattern("EFE")
                .pattern(" B ")
                .unlockedBy("has_machine_frame", has(AS7Items.MACHINE_FRAME.get()))
                .save(recipeOutput, AS7Tech.id("alloy_smelter"));

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, AS7Blocks.BASIC_ENERGY_CABLE.get(), 8)
                .define('R', Items.REDSTONE)
                .define('O', AS7Tags.Items.INGOTS_OSMIUM)
                .pattern("OOO")
                .pattern("RRR")
                .pattern("OOO")
                .unlockedBy("has_osmium_ingot", has(AS7Tags.Items.INGOTS_OSMIUM))
                .save(recipeOutput, AS7Tech.id("basic_energy_cable"));
    }

    private static void customMachineRecipes(RecipeOutput recipeOutput) {
        recipeOutput.accept(AS7Tech.id("crushing/osmium_ore"), new CrusherRecipe("osmium",
                Ingredient.of(AS7Tags.Items.ORES_OSMIUM), new ItemStack(AS7Items.OSMIUM_DUST.get(), 2), 200, 32), null);
        recipeOutput.accept(AS7Tech.id("crushing/raw_osmium"), new CrusherRecipe("osmium",
                Ingredient.of(AS7Tags.Items.RAW_MATERIALS_OSMIUM), new ItemStack(AS7Items.OSMIUM_DUST.get(), 2), 180, 32), null);

        recipeOutput.accept(AS7Tech.id("alloying/basic_alloy_ingot"), new AlloyRecipe("basic_alloy",
                List.of(Ingredient.of(AS7Tags.Items.DUSTS_OSMIUM), Ingredient.of(Items.COPPER_INGOT)),
                new ItemStack(AS7Items.BASIC_ALLOY_INGOT.get()), 240, 48), null);
        recipeOutput.accept(AS7Tech.id("alloying/mixed_alloy_blend"), new AlloyRecipe("basic_alloy",
                List.of(Ingredient.of(AS7Tags.Items.DUSTS_OSMIUM), Ingredient.of(Items.REDSTONE)),
                new ItemStack(AS7Items.MIXED_ALLOY_BLEND.get(), 2), 160, 32), null);
    }

    private static <T extends net.minecraft.world.item.crafting.AbstractCookingRecipe> void cooking(RecipeOutput recipeOutput, RecipeSerializer<T> serializer,
            net.minecraft.world.item.crafting.AbstractCookingRecipe.Factory<T> factory, String group, ItemStack result, int cookingTime) {
        SimpleCookingRecipeBuilder.generic(Ingredient.of(AS7Items.RAW_OSMIUM.get()), RecipeCategory.MISC, result.getItem(), 0.7F, cookingTime, serializer, factory)
                .group(group)
                .unlockedBy("has_raw_osmium", has(AS7Items.RAW_OSMIUM.get()))
                .save(recipeOutput, AS7Tech.id(group + "/osmium_ingot_from_raw_osmium"));
        SimpleCookingRecipeBuilder.generic(Ingredient.of(AS7Tags.Items.DUSTS_OSMIUM), RecipeCategory.MISC, result.getItem(), 0.7F, cookingTime, serializer, factory)
                .group(group)
                .unlockedBy("has_osmium_dust", has(AS7Tags.Items.DUSTS_OSMIUM))
                .save(recipeOutput, AS7Tech.id(group + "/osmium_ingot_from_dust"));
    }
}
