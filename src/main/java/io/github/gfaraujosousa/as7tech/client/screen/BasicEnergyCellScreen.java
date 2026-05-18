package io.github.gfaraujosousa.as7tech.client.screen;

import io.github.gfaraujosousa.as7tech.common.menu.BasicEnergyCellMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class BasicEnergyCellScreen extends BaseMachineScreen<BasicEnergyCellMenu> {
    public BasicEnergyCellScreen(BasicEnergyCellMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }
}
