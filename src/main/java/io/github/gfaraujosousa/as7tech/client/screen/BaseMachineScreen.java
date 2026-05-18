package io.github.gfaraujosousa.as7tech.client.screen;

import io.github.gfaraujosousa.as7tech.common.menu.BaseMachineMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public abstract class BaseMachineScreen<T extends BaseMachineMenu> extends AbstractContainerScreen<T> {
    private static final int PANEL_COLOR = 0xFF101014;
    private static final int PANEL_BORDER_COLOR = 0xFF7C2DFF;
    private static final int SLOT_COLOR = 0xFF1B1B22;
    private static final int ENERGY_EMPTY_COLOR = 0xFF050506;
    private static final int ENERGY_FILL_COLOR = 0xFF39FF8A;
    private static final int PROGRESS_EMPTY_COLOR = 0xFF20202A;
    private static final int PROGRESS_FILL_COLOR = 0xFF9D4DFF;

    protected BaseMachineScreen(T menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
        this.inventoryLabelY = 72;
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
        this.renderEnergyTooltip(guiGraphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        int left = this.leftPos;
        int top = this.topPos;
        guiGraphics.fill(left, top, left + this.imageWidth, top + this.imageHeight, PANEL_COLOR);
        guiGraphics.fill(left, top, left + this.imageWidth, top + 1, PANEL_BORDER_COLOR);
        guiGraphics.fill(left, top + this.imageHeight - 1, left + this.imageWidth, top + this.imageHeight, PANEL_BORDER_COLOR);
        guiGraphics.fill(left, top, left + 1, top + this.imageHeight, PANEL_BORDER_COLOR);
        guiGraphics.fill(left + this.imageWidth - 1, top, left + this.imageWidth, top + this.imageHeight, PANEL_BORDER_COLOR);

        this.renderSlotArea(guiGraphics, left, top);
        this.renderEnergyBar(guiGraphics, left + 10, top + 18, 12, 50);
        this.renderProgressBar(guiGraphics, left + 80, top + 38, 24, 8);
        this.renderMachineSpecificBackground(guiGraphics, left, top);
    }

    protected void renderMachineSpecificBackground(GuiGraphics guiGraphics, int left, int top) {
    }

    protected void renderSlotArea(GuiGraphics guiGraphics, int left, int top) {
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                this.renderSlotBackground(guiGraphics, left + 7 + column * 18, top + 83 + row * 18);
            }
        }
        for (int column = 0; column < 9; column++) {
            this.renderSlotBackground(guiGraphics, left + 7 + column * 18, top + 141);
        }
    }

    protected void renderSlotBackground(GuiGraphics guiGraphics, int x, int y) {
        guiGraphics.fill(x, y, x + 18, y + 18, 0xFF08080C);
        guiGraphics.fill(x + 1, y + 1, x + 17, y + 17, SLOT_COLOR);
    }

    protected void renderEnergyBar(GuiGraphics guiGraphics, int x, int y, int width, int height) {
        guiGraphics.fill(x, y, x + width, y + height, ENERGY_EMPTY_COLOR);
        int maxEnergy = Math.max(1, this.menu.maxEnergyStored());
        int filledHeight = (int) ((long) this.menu.energyStored() * height / maxEnergy);
        guiGraphics.fill(x + 1, y + height - filledHeight, x + width - 1, y + height - 1, ENERGY_FILL_COLOR);
    }

    protected void renderProgressBar(GuiGraphics guiGraphics, int x, int y, int width, int height) {
        guiGraphics.fill(x, y, x + width, y + height, PROGRESS_EMPTY_COLOR);
        int maxProgress = Math.max(1, this.menu.maxProcessingProgress());
        int filledWidth = (int) ((long) this.menu.processingProgress() * width / maxProgress);
        guiGraphics.fill(x, y, x + filledWidth, y + height, PROGRESS_FILL_COLOR);
    }

    private void renderEnergyTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        int energyX = this.leftPos + 10;
        int energyY = this.topPos + 18;
        if (mouseX >= energyX && mouseX < energyX + 12 && mouseY >= energyY && mouseY < energyY + 50) {
            guiGraphics.renderTooltip(this.font, Component.literal(this.menu.energyStored() + " / " + this.menu.maxEnergyStored() + " FE"), mouseX, mouseY);
        }
    }
}
