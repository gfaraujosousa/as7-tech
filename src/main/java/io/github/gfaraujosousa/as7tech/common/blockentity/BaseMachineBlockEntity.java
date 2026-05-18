package io.github.gfaraujosousa.as7tech.common.blockentity;

import io.github.gfaraujosousa.as7tech.common.energy.EnergyStorageComponent;
import io.github.gfaraujosousa.as7tech.common.machine.ItemInventoryComponent;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.energy.IEnergyStorage;
import net.neoforged.neoforge.items.IItemHandler;
import org.jetbrains.annotations.Nullable;

public abstract class BaseMachineBlockEntity extends BlockEntity implements MenuProvider {
    public static final int DATA_ENERGY_STORED = 0;
    public static final int DATA_MAX_ENERGY_STORED = 1;
    public static final int DATA_PROCESSING_PROGRESS = 2;
    public static final int DATA_MAX_PROCESSING_PROGRESS = 3;
    public static final int DATA_BURN_TIME_REMAINING = 4;
    public static final int DATA_MAX_BURN_TIME = 5;
    public static final int DATA_COUNT = 6;

    protected final ItemInventoryComponent inventory;
    protected final EnergyStorageComponent energyStorage;
    protected int processingProgress;
    protected int maxProcessingProgress;

    private final ContainerData dataAccess = new ContainerData() {
        @Override
        public int get(int index) {
            return switch (index) {
                case DATA_ENERGY_STORED -> BaseMachineBlockEntity.this.energyStorage.getEnergyStored();
                case DATA_MAX_ENERGY_STORED -> BaseMachineBlockEntity.this.energyStorage.getMaxEnergyStored();
                case DATA_PROCESSING_PROGRESS -> BaseMachineBlockEntity.this.processingProgress;
                case DATA_MAX_PROCESSING_PROGRESS -> BaseMachineBlockEntity.this.maxProcessingProgress;
                case DATA_BURN_TIME_REMAINING -> BaseMachineBlockEntity.this.getBurnTimeRemaining();
                case DATA_MAX_BURN_TIME -> BaseMachineBlockEntity.this.getMaxBurnTime();
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            if (index == DATA_PROCESSING_PROGRESS) {
                BaseMachineBlockEntity.this.processingProgress = value;
            } else if (index == DATA_MAX_PROCESSING_PROGRESS) {
                BaseMachineBlockEntity.this.maxProcessingProgress = value;
            } else if (index == DATA_ENERGY_STORED) {
                BaseMachineBlockEntity.this.energyStorage.setEnergyStored(value);
            }
        }

        @Override
        public int getCount() {
            return DATA_COUNT;
        }
    };

    protected BaseMachineBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState blockState, int slotCount, java.util.Set<Integer> outputSlots,
            int energyCapacity, int energyTransferRate) {
        super(type, pos, blockState);
        this.inventory = new ItemInventoryComponent(slotCount, outputSlots, this::setChangedAndNotify);
        this.energyStorage = new EnergyStorageComponent(energyCapacity, energyTransferRate, energyTransferRate, this::setChangedAndNotify);
    }

    public ItemInventoryComponent getInventory() {
        return this.inventory;
    }

    public IItemHandler getItemHandler(@Nullable Direction side) {
        return this.inventory;
    }

    public IEnergyStorage getEnergyStorage(@Nullable Direction side) {
        return this.energyStorage;
    }

    public ContainerData getDataAccess() {
        return this.dataAccess;
    }

    public int getBurnTimeRemaining() {
        return 0;
    }

    public int getMaxBurnTime() {
        return 0;
    }

    protected boolean consumeEnergyForTick(int energyPerTick) {
        if (this.energyStorage.getEnergyStored() < energyPerTick) {
            return false;
        }
        this.energyStorage.extractEnergy(energyPerTick, false);
        return true;
    }

    protected boolean canStoreOutput(int outputSlotIndex, ItemStack recipeOutput) {
        if (recipeOutput.isEmpty()) {
            return false;
        }

        ItemStack storedOutput = this.inventory.getStackInSlot(outputSlotIndex);
        if (storedOutput.isEmpty()) {
            return recipeOutput.getCount() <= recipeOutput.getMaxStackSize();
        }

        return ItemStack.isSameItemSameComponents(storedOutput, recipeOutput)
                && storedOutput.getCount() + recipeOutput.getCount() <= storedOutput.getMaxStackSize();
    }

    protected void storeOutput(int outputSlotIndex, ItemStack recipeOutput) {
        ItemStack storedOutput = this.inventory.getStackInSlot(outputSlotIndex);
        if (storedOutput.isEmpty()) {
            this.inventory.setStackInSlot(outputSlotIndex, recipeOutput.copy());
        } else {
            storedOutput.grow(recipeOutput.getCount());
            this.inventory.setStackInSlot(outputSlotIndex, storedOutput);
        }
    }

    public void dropInventoryContents(Level level, BlockPos pos) {
        for (int slot = 0; slot < this.inventory.getSlots(); slot++) {
            ItemStack stack = this.inventory.getStackInSlot(slot);
            if (!stack.isEmpty()) {
                Containers.dropItemStack(level, pos.getX(), pos.getY(), pos.getZ(), stack.copy());
                this.inventory.setStackInSlot(slot, ItemStack.EMPTY);
            }
        }
    }

    protected void setChangedAndNotify() {
        this.setChanged();
        if (this.level != null && !this.level.isClientSide) {
            this.level.sendBlockUpdated(this.worldPosition, this.getBlockState(), this.getBlockState(), 3);
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("Inventory", this.inventory.serializeNBT(registries));
        tag.putInt("Energy", this.energyStorage.getEnergyStored());
        tag.putInt("ProcessingProgress", this.processingProgress);
        tag.putInt("MaxProcessingProgress", this.maxProcessingProgress);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("Inventory")) {
            this.inventory.deserializeNBT(registries, tag.getCompound("Inventory"));
        }
        this.energyStorage.setEnergyStored(tag.getInt("Energy"));
        this.processingProgress = tag.getInt("ProcessingProgress");
        this.maxProcessingProgress = tag.getInt("MaxProcessingProgress");
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        CompoundTag tag = super.getUpdateTag(registries);
        this.saveAdditional(tag, registries);
        return tag;
    }

    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    public boolean stillValid(Player player) {
        return this.level != null && this.level.getBlockEntity(this.worldPosition) == this && player.canInteractWithBlock(this.worldPosition, 4.0);
    }

    @Override
    public abstract Component getDisplayName();

    @Nullable
    @Override
    public abstract AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player);
}
