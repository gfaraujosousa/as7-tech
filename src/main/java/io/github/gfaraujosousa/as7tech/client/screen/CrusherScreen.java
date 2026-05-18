package io.github.gfaraujosousa.as7tech.client.screen;

import io.github.gfaraujosousa.as7tech.common.menu.CrusherMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class CrusherScreen extends BaseMachineScreen<CrusherMenu> {
    public CrusherScreen(CrusherMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }

    @Override
    protected void renderMachineSpecificBackground(GuiGraphics guiGraphics, int left, int top) {
        this.renderSlotBackground(guiGraphics, left + 55, top + 34);
        this.renderSlotBackground(guiGraphics, left + 115, top + 34);
    }
}
