package io.github.gfaraujosousa.as7tech.common.blockentity;

import io.github.gfaraujosousa.as7tech.common.config.AS7Config;
import io.github.gfaraujosousa.as7tech.common.menu.ElectricFurnaceMenu;
import io.github.gfaraujosousa.as7tech.registry.AS7BlockEntities;
import java.util.Optional;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class ElectricFurnaceBlockEntity extends BaseMachineBlockEntity {
    private static final int INPUT_SLOT = 0;
    private static final int OUTPUT_SLOT = 1;

    private final RecipeManager.CachedCheck<SingleRecipeInput, SmeltingRecipe> recipeCheck = RecipeManager.createCheck(RecipeType.SMELTING);

    public ElectricFurnaceBlockEntity(BlockPos pos, BlockState blockState) {
        super(AS7BlockEntities.ELECTRIC_FURNACE.get(), pos, blockState, 2, Set.of(OUTPUT_SLOT), 80_000, 2_000);
        this.maxProcessingProgress = AS7Config.ELECTRIC_FURNACE_PROCESSING_TIME.get();
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, ElectricFurnaceBlockEntity blockEntity) {
        blockEntity.processServerTick(level);
    }

    private void processServerTick(Level level) {
        ItemStack inputStack = this.inventory.getStackInSlot(INPUT_SLOT);
        SingleRecipeInput recipeInput = new SingleRecipeInput(inputStack);
        Optional<RecipeHolder<SmeltingRecipe>> recipeHolder = this.recipeCheck.getRecipeFor(recipeInput, level);
        if (recipeHolder.isEmpty()) {
            this.resetProcessing();
            return;
        }

        ItemStack outputStack = recipeHolder.get().value().assemble(recipeInput, level.registryAccess());
        this.maxProcessingProgress = AS7Config.ELECTRIC_FURNACE_PROCESSING_TIME.get();
        if (!this.canStoreOutput(OUTPUT_SLOT, outputStack)) {
            this.resetProcessing();
            return;
        }

        if (!this.consumeEnergyForTick(AS7Config.ELECTRIC_FURNACE_ENERGY_PER_TICK.get())) {
            return;
        }

        this.processingProgress++;
        if (this.processingProgress >= this.maxProcessingProgress) {
            inputStack.shrink(1);
            this.inventory.setStackInSlot(INPUT_SLOT, inputStack);
            this.storeOutput(OUTPUT_SLOT, outputStack);
            this.processingProgress = 0;
        }
        this.setChangedAndNotify();
    }

    private void resetProcessing() {
        if (this.processingProgress != 0) {
            this.processingProgress = 0;
            this.setChangedAndNotify();
        }
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.as7_tech.electric_furnace");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new ElectricFurnaceMenu(containerId, playerInventory, this, this.getDataAccess());
    }
}
