package io.github.gfaraujosousa.as7tech.common.blockentity;

import io.github.gfaraujosousa.as7tech.common.config.AS7Config;
import io.github.gfaraujosousa.as7tech.common.menu.BasicGeneratorMenu;
import io.github.gfaraujosousa.as7tech.registry.AS7BlockEntities;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import org.jetbrains.annotations.Nullable;

public class BasicGeneratorBlockEntity extends BaseMachineBlockEntity {
    private static final int FUEL_SLOT = 0;

    private int burnTimeRemaining;
    private int maxBurnTime;

    public BasicGeneratorBlockEntity(BlockPos pos, BlockState blockState) {
        super(AS7BlockEntities.BASIC_GENERATOR.get(), pos, blockState, 1, Set.of(),
                AS7Config.GENERATOR_ENERGY_CAPACITY.get(), AS7Config.ENERGY_STORAGE_TRANSFER_RATE.get());
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, BasicGeneratorBlockEntity blockEntity) {
        blockEntity.generateEnergy();
        blockEntity.pushEnergyToNeighbors(level, pos);
    }

    @Override
    public int getBurnTimeRemaining() {
        return this.burnTimeRemaining;
    }

    @Override
    public int getMaxBurnTime() {
        return this.maxBurnTime;
    }

    private void generateEnergy() {
        if (this.energyStorage.getEnergyStored() >= this.energyStorage.getMaxEnergyStored()) {
            return;
        }

        if (this.burnTimeRemaining <= 0) {
            this.tryConsumeFuel();
        }

        if (this.burnTimeRemaining > 0) {
            int acceptedEnergy = this.energyStorage.addEnergy(AS7Config.GENERATOR_FE_PER_TICK.get(), false);
            if (acceptedEnergy > 0) {
                this.burnTimeRemaining--;
                this.setChangedAndNotify();
            }
        }
    }

    private void tryConsumeFuel() {
        ItemStack fuelStack = this.inventory.getStackInSlot(FUEL_SLOT);
        if (fuelStack.isEmpty() || !AbstractFurnaceBlockEntity.isFuel(fuelStack)) {
            return;
        }

        int vanillaBurnTime = fuelStack.getBurnTime(null);
        if (vanillaBurnTime <= 0) {
            return;
        }

        this.maxBurnTime = Math.max(1, (int) (vanillaBurnTime * AS7Config.GENERATOR_FUEL_EFFICIENCY.get()));
        this.burnTimeRemaining = this.maxBurnTime;

        ItemStack remainder = fuelStack.getCraftingRemainingItem();
        fuelStack.shrink(1);
        if (fuelStack.isEmpty() && !remainder.isEmpty()) {
            this.inventory.setStackInSlot(FUEL_SLOT, remainder);
        } else {
            this.inventory.setStackInSlot(FUEL_SLOT, fuelStack);
        }
    }

    private void pushEnergyToNeighbors(Level level, BlockPos pos) {
        for (Direction direction : Direction.values()) {
            if (this.energyStorage.getEnergyStored() <= 0) {
                return;
            }
            BlockPos neighborPos = pos.relative(direction);
            IEnergyStorage targetStorage = level.getCapability(Capabilities.EnergyStorage.BLOCK, neighborPos, direction.getOpposite());
            if (targetStorage == null || !targetStorage.canReceive()) {
                continue;
            }
            int extractableEnergy = this.energyStorage.extractEnergy(AS7Config.ENERGY_STORAGE_TRANSFER_RATE.get(), true);
            int acceptedEnergy = targetStorage.receiveEnergy(extractableEnergy, false);
            if (acceptedEnergy > 0) {
                this.energyStorage.extractEnergy(acceptedEnergy, false);
            }
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("BurnTimeRemaining", this.burnTimeRemaining);
        tag.putInt("MaxBurnTime", this.maxBurnTime);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        this.burnTimeRemaining = tag.getInt("BurnTimeRemaining");
        this.maxBurnTime = tag.getInt("MaxBurnTime");
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.as7_tech.basic_generator");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new BasicGeneratorMenu(containerId, playerInventory, this, this.getDataAccess());
    }
}
