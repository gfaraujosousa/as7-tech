package io.github.gfaraujosousa.as7tech.common.menu;

import io.github.gfaraujosousa.as7tech.common.blockentity.BasicGeneratorBlockEntity;
import io.github.gfaraujosousa.as7tech.common.machine.ItemInventoryComponent;
import io.github.gfaraujosousa.as7tech.registry.AS7Blocks;
import io.github.gfaraujosousa.as7tech.registry.AS7Menus;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;

public class BasicGeneratorMenu extends BaseMachineMenu {
    public BasicGeneratorMenu(int containerId, Inventory playerInventory, RegistryFriendlyByteBuf extraData) {
        this(containerId, playerInventory, extraData.readBlockPos(), new ItemInventoryComponent(1, Set.of(), () -> {
        }), new SimpleContainerData(6));
    }

    public BasicGeneratorMenu(int containerId, Inventory playerInventory, BasicGeneratorBlockEntity blockEntity, ContainerData dataAccess) {
        this(containerId, playerInventory, blockEntity.getBlockPos(), blockEntity.getInventory(), dataAccess);
    }

    private BasicGeneratorMenu(int containerId, Inventory playerInventory, BlockPos blockPos, ItemInventoryComponent inventory, ContainerData dataAccess) {
        super(AS7Menus.BASIC_GENERATOR.get(), containerId, playerInventory, AS7Blocks.BASIC_GENERATOR.get(), blockPos, inventory, dataAccess);
        this.addMachineSlot(inventory, 0, 80, 35);
        this.addPlayerInventorySlots(playerInventory);
    }
}
