package io.github.gfaraujosousa.as7tech.common.menu;

import io.github.gfaraujosousa.as7tech.common.blockentity.ElectricFurnaceBlockEntity;
import io.github.gfaraujosousa.as7tech.common.machine.ItemInventoryComponent;
import io.github.gfaraujosousa.as7tech.registry.AS7Blocks;
import io.github.gfaraujosousa.as7tech.registry.AS7Menus;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;

public class ElectricFurnaceMenu extends BaseMachineMenu {
    public ElectricFurnaceMenu(int containerId, Inventory playerInventory, RegistryFriendlyByteBuf extraData) {
        this(containerId, playerInventory, extraData.readBlockPos(), new ItemInventoryComponent(2, Set.of(1), () -> {
        }), new SimpleContainerData(6));
    }

    public ElectricFurnaceMenu(int containerId, Inventory playerInventory, ElectricFurnaceBlockEntity blockEntity, ContainerData dataAccess) {
        this(containerId, playerInventory, blockEntity.getBlockPos(), blockEntity.getInventory(), dataAccess);
    }

    private ElectricFurnaceMenu(int containerId, Inventory playerInventory, BlockPos blockPos, ItemInventoryComponent inventory, ContainerData dataAccess) {
        super(AS7Menus.ELECTRIC_FURNACE.get(), containerId, playerInventory, AS7Blocks.ELECTRIC_FURNACE.get(), blockPos, inventory, dataAccess);
        this.addMachineSlot(inventory, 0, 56, 35);
        this.addMachineSlot(inventory, 1, 116, 35);
        this.addPlayerInventorySlots(playerInventory);
    }
}
