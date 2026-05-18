package io.github.gfaraujosousa.as7tech.common.blockentity;

import io.github.gfaraujosousa.as7tech.common.config.AS7Config;
import io.github.gfaraujosousa.as7tech.common.menu.AlloySmelterMenu;
import io.github.gfaraujosousa.as7tech.common.recipe.AlloyRecipe;
import io.github.gfaraujosousa.as7tech.common.recipe.MachineRecipeInput;
import io.github.gfaraujosousa.as7tech.registry.AS7BlockEntities;
import io.github.gfaraujosousa.as7tech.registry.AS7RecipeTypes;
import java.util.List;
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
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class AlloySmelterBlockEntity extends BaseMachineBlockEntity {
    private static final int FIRST_INPUT_SLOT = 0;
    private static final int SECOND_INPUT_SLOT = 1;
    private static final int OUTPUT_SLOT = 2;

    private final RecipeManager.CachedCheck<MachineRecipeInput, AlloyRecipe> recipeCheck = RecipeManager.createCheck(AS7RecipeTypes.ALLOYING.get());

    public AlloySmelterBlockEntity(BlockPos pos, BlockState blockState) {
        super(AS7BlockEntities.ALLOY_SMELTER.get(), pos, blockState, 3, Set.of(OUTPUT_SLOT), 120_000, 2_000);
        this.maxProcessingProgress = AS7Config.ALLOY_MACHINE_PROCESSING_TIME.get();
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, AlloySmelterBlockEntity blockEntity) {
        blockEntity.processServerTick(level);
    }

    private void processServerTick(Level level) {
        MachineRecipeInput recipeInput = new MachineRecipeInput(List.of(
                this.inventory.getStackInSlot(FIRST_INPUT_SLOT),
                this.inventory.getStackInSlot(SECOND_INPUT_SLOT)));
        Optional<RecipeHolder<AlloyRecipe>> recipeHolder = this.recipeCheck.getRecipeFor(recipeInput, level);
        if (recipeHolder.isEmpty()) {
            this.resetProcessing();
            return;
        }

        AlloyRecipe recipe = recipeHolder.get().value();
        ItemStack outputStack = recipe.assemble(recipeInput, level.registryAccess());
        this.maxProcessingProgress = recipe.processingTimeOrDefault(AS7Config.ALLOY_MACHINE_PROCESSING_TIME.get());
        if (!this.canStoreOutput(OUTPUT_SLOT, outputStack)) {
            this.resetProcessing();
            return;
        }

        int energyPerTick = recipe.energyPerTickOrDefault(AS7Config.ALLOY_MACHINE_ENERGY_PER_TICK.get());
        if (!this.consumeEnergyForTick(energyPerTick)) {
            return;
        }

        this.processingProgress++;
        if (this.processingProgress >= this.maxProcessingProgress) {
            this.inventory.getStackInSlot(FIRST_INPUT_SLOT).shrink(1);
            this.inventory.getStackInSlot(SECOND_INPUT_SLOT).shrink(1);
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
        return Component.translatable("block.as7_tech.alloy_smelter");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new AlloySmelterMenu(containerId, playerInventory, this, this.getDataAccess());
    }
}
