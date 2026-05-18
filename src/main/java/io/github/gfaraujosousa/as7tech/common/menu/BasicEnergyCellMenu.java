package io.github.gfaraujosousa.as7tech.common.menu;

import io.github.gfaraujosousa.as7tech.common.blockentity.BasicEnergyCellBlockEntity;
import io.github.gfaraujosousa.as7tech.common.machine.ItemInventoryComponent;
import io.github.gfaraujosousa.as7tech.registry.AS7Blocks;
import io.github.gfaraujosousa.as7tech.registry.AS7Menus;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;

public class BasicEnergyCellMenu extends BaseMachineMenu {
    public BasicEnergyCellMenu(int containerId, Inventory playerInventory, RegistryFriendlyByteBuf extraData) {
        this(containerId, playerInventory, extraData.readBlockPos(), new ItemInventoryComponent(0, Set.of(), () -> {
        }), new SimpleContainerData(6));
    }

    public BasicEnergyCellMenu(int containerId, Inventory playerInventory, BasicEnergyCellBlockEntity blockEntity, ContainerData dataAccess) {
        this(containerId, playerInventory, blockEntity.getBlockPos(), blockEntity.getInventory(), dataAccess);
    }

    private BasicEnergyCellMenu(int containerId, Inventory playerInventory, BlockPos blockPos, ItemInventoryComponent inventory, ContainerData dataAccess) {
        super(AS7Menus.BASIC_ENERGY_CELL.get(), containerId, playerInventory, AS7Blocks.BASIC_ENERGY_CELL.get(), blockPos, inventory, dataAccess);
        this.addPlayerInventorySlots(playerInventory);
    }
}
