package io.github.gfaraujosousa.as7tech.common.menu;

import io.github.gfaraujosousa.as7tech.common.blockentity.BaseMachineBlockEntity;
import io.github.gfaraujosousa.as7tech.common.machine.ItemInventoryComponent;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.items.SlotItemHandler;
import org.jetbrains.annotations.Nullable;

public abstract class BaseMachineMenu extends AbstractContainerMenu {
    protected static final int PLAYER_INVENTORY_X = 8;
    protected static final int PLAYER_INVENTORY_Y = 84;
    protected static final int HOTBAR_Y = 142;

    private final Block ownerBlock;
    private final BlockPos blockPos;
    private final ContainerData dataAccess;
    private final int machineSlotCount;

    protected BaseMachineMenu(@Nullable MenuType<?> menuType, int containerId, Inventory playerInventory, Block ownerBlock, BlockPos blockPos,
            ItemInventoryComponent inventory, ContainerData dataAccess) {
        super(menuType, containerId);
        checkContainerDataCount(dataAccess, BaseMachineBlockEntity.DATA_COUNT);
        this.ownerBlock = ownerBlock;
        this.blockPos = blockPos;
        this.dataAccess = dataAccess;
        this.machineSlotCount = inventory.getSlots();
        this.addDataSlots(dataAccess);
    }

    protected void addMachineSlot(ItemInventoryComponent inventory, int slot, int x, int y) {
        this.addSlot(new SlotItemHandler(inventory, slot, x, y));
    }

    protected void addPlayerInventorySlots(Inventory playerInventory) {
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                this.addSlot(new Slot(playerInventory, column + row * 9 + 9, PLAYER_INVENTORY_X + column * 18, PLAYER_INVENTORY_Y + row * 18));
            }
        }

        for (int hotbarSlot = 0; hotbarSlot < 9; hotbarSlot++) {
            this.addSlot(new Slot(playerInventory, hotbarSlot, PLAYER_INVENTORY_X + hotbarSlot * 18, HOTBAR_Y));
        }
    }

    public int energyStored() {
        return this.dataAccess.get(BaseMachineBlockEntity.DATA_ENERGY_STORED);
    }

    public int maxEnergyStored() {
        return this.dataAccess.get(BaseMachineBlockEntity.DATA_MAX_ENERGY_STORED);
    }

    public int processingProgress() {
        return this.dataAccess.get(BaseMachineBlockEntity.DATA_PROCESSING_PROGRESS);
    }

    public int maxProcessingProgress() {
        return this.dataAccess.get(BaseMachineBlockEntity.DATA_MAX_PROCESSING_PROGRESS);
    }

    public int burnTimeRemaining() {
        return this.dataAccess.get(BaseMachineBlockEntity.DATA_BURN_TIME_REMAINING);
    }

    public int maxBurnTime() {
        return this.dataAccess.get(BaseMachineBlockEntity.DATA_MAX_BURN_TIME);
    }

    @Override
    public boolean stillValid(Player player) {
        return player.level().getBlockState(this.blockPos).is(this.ownerBlock) && player.canInteractWithBlock(this.blockPos, 4.0);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack movedStack = ItemStack.EMPTY;
        Slot clickedSlot = this.slots.get(index);
        if (clickedSlot == null || !clickedSlot.hasItem()) {
            return ItemStack.EMPTY;
        }

        ItemStack clickedStack = clickedSlot.getItem();
        movedStack = clickedStack.copy();

        if (index < this.machineSlotCount) {
            if (!this.moveItemStackTo(clickedStack, this.machineSlotCount, this.slots.size(), true)) {
                return ItemStack.EMPTY;
            }
        } else if (!this.moveItemStackTo(clickedStack, 0, this.machineSlotCount, false)) {
            return ItemStack.EMPTY;
        }

        if (clickedStack.isEmpty()) {
            clickedSlot.setByPlayer(ItemStack.EMPTY);
        } else {
            clickedSlot.setChanged();
        }

        return movedStack;
    }
}
