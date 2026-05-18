package io.github.gfaraujosousa.as7tech.client.screen;

import io.github.gfaraujosousa.as7tech.common.menu.BasicGeneratorMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class BasicGeneratorScreen extends BaseMachineScreen<BasicGeneratorMenu> {
    public BasicGeneratorScreen(BasicGeneratorMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }

    @Override
    protected void renderMachineSpecificBackground(GuiGraphics guiGraphics, int left, int top) {
        this.renderSlotBackground(guiGraphics, left + 79, top + 34);
        int maxBurnTime = Math.max(1, this.menu.maxBurnTime());
        int burnHeight = (int) ((long) this.menu.burnTimeRemaining() * 14 / maxBurnTime);
        guiGraphics.fill(left + 82, top + 57 - burnHeight, left + 94, top + 57, 0xFFFFB238);
    }
}
