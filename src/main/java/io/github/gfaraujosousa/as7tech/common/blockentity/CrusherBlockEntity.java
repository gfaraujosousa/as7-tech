package io.github.gfaraujosousa.as7tech.common.blockentity;

import io.github.gfaraujosousa.as7tech.common.config.AS7Config;
import io.github.gfaraujosousa.as7tech.common.menu.CrusherMenu;
import io.github.gfaraujosousa.as7tech.common.recipe.CrusherRecipe;
import io.github.gfaraujosousa.as7tech.registry.AS7BlockEntities;
import io.github.gfaraujosousa.as7tech.registry.AS7RecipeTypes;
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
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class CrusherBlockEntity extends BaseMachineBlockEntity {
    private static final int INPUT_SLOT = 0;
    private static final int OUTPUT_SLOT = 1;

    private final RecipeManager.CachedCheck<SingleRecipeInput, CrusherRecipe> recipeCheck = RecipeManager.createCheck(AS7RecipeTypes.CRUSHING.get());

    public CrusherBlockEntity(BlockPos pos, BlockState blockState) {
        super(AS7BlockEntities.CRUSHER.get(), pos, blockState, 2, Set.of(OUTPUT_SLOT), 80_000, 2_000);
        this.maxProcessingProgress = AS7Config.CRUSHER_PROCESSING_TIME.get();
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, CrusherBlockEntity blockEntity) {
        blockEntity.processServerTick(level);
    }

    private void processServerTick(Level level) {
        ItemStack inputStack = this.inventory.getStackInSlot(INPUT_SLOT);
        SingleRecipeInput recipeInput = new SingleRecipeInput(inputStack);
        Optional<RecipeHolder<CrusherRecipe>> recipeHolder = this.recipeCheck.getRecipeFor(recipeInput, level);
        if (recipeHolder.isEmpty()) {
            this.resetProcessing();
            return;
        }

        CrusherRecipe recipe = recipeHolder.get().value();
        ItemStack outputStack = recipe.assemble(recipeInput, level.registryAccess());
        this.maxProcessingProgress = recipe.processingTimeOrDefault(AS7Config.CRUSHER_PROCESSING_TIME.get());
        if (!this.canStoreOutput(OUTPUT_SLOT, outputStack)) {
            this.resetProcessing();
            return;
        }

        int energyPerTick = recipe.energyPerTickOrDefault(AS7Config.CRUSHER_ENERGY_PER_TICK.get());
        if (!this.consumeEnergyForTick(energyPerTick)) {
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
        return Component.translatable("block.as7_tech.crusher");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new CrusherMenu(containerId, playerInventory, this, this.getDataAccess());
    }
}
