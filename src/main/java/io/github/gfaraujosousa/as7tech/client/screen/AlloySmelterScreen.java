package io.github.gfaraujosousa.as7tech.client.screen;

import io.github.gfaraujosousa.as7tech.common.menu.AlloySmelterMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class AlloySmelterScreen extends BaseMachineScreen<AlloySmelterMenu> {
    public AlloySmelterScreen(AlloySmelterMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }

    @Override
    protected void renderMachineSpecificBackground(GuiGraphics guiGraphics, int left, int top) {
        this.renderSlotBackground(guiGraphics, left + 43, top + 34);
        this.renderSlotBackground(guiGraphics, left + 67, top + 34);
        this.renderSlotBackground(guiGraphics, left + 123, top + 34);
    }
}
