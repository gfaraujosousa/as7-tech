package io.github.gfaraujosousa.as7tech.common.blockentity;

import io.github.gfaraujosousa.as7tech.common.config.AS7Config;
import io.github.gfaraujosousa.as7tech.common.menu.BasicEnergyCellMenu;
import io.github.gfaraujosousa.as7tech.registry.AS7BlockEntities;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class BasicEnergyCellBlockEntity extends BaseMachineBlockEntity {
    public BasicEnergyCellBlockEntity(BlockPos pos, BlockState blockState) {
        super(AS7BlockEntities.BASIC_ENERGY_CELL.get(), pos, blockState, 0, Set.of(),
                AS7Config.ENERGY_STORAGE_CAPACITY.get(), AS7Config.ENERGY_STORAGE_TRANSFER_RATE.get());
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.as7_tech.basic_energy_cell");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new BasicEnergyCellMenu(containerId, playerInventory, this, this.getDataAccess());
    }
}
