package io.github.gfaraujosousa.as7tech.common.menu;

import io.github.gfaraujosousa.as7tech.common.blockentity.AlloySmelterBlockEntity;
import io.github.gfaraujosousa.as7tech.common.machine.ItemInventoryComponent;
import io.github.gfaraujosousa.as7tech.registry.AS7Blocks;
import io.github.gfaraujosousa.as7tech.registry.AS7Menus;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;

public class AlloySmelterMenu extends BaseMachineMenu {
    public AlloySmelterMenu(int containerId, Inventory playerInventory, RegistryFriendlyByteBuf extraData) {
        this(containerId, playerInventory, extraData.readBlockPos(), new ItemInventoryComponent(3, Set.of(2), () -> {
        }), new SimpleContainerData(6));
    }

    public AlloySmelterMenu(int containerId, Inventory playerInventory, AlloySmelterBlockEntity blockEntity, ContainerData dataAccess) {
        this(containerId, playerInventory, blockEntity.getBlockPos(), blockEntity.getInventory(), dataAccess);
    }

    private AlloySmelterMenu(int containerId, Inventory playerInventory, BlockPos blockPos, ItemInventoryComponent inventory, ContainerData dataAccess) {
        super(AS7Menus.ALLOY_SMELTER.get(), containerId, playerInventory, AS7Blocks.ALLOY_SMELTER.get(), blockPos, inventory, dataAccess);
        this.addMachineSlot(inventory, 0, 44, 35);
        this.addMachineSlot(inventory, 1, 68, 35);
        this.addMachineSlot(inventory, 2, 124, 35);
        this.addPlayerInventorySlots(playerInventory);
    }
}
