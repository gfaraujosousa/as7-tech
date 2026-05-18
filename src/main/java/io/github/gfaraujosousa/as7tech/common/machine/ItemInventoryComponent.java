package io.github.gfaraujosousa.as7tech.common.machine;

import java.util.Set;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.ItemStackHandler;

public class ItemInventoryComponent extends ItemStackHandler {
    private final Runnable changeListener;
    private final Set<Integer> outputSlots;

    public ItemInventoryComponent(int slotCount, Set<Integer> outputSlots, Runnable changeListener) {
        super(slotCount);
        this.outputSlots = outputSlots;
        this.changeListener = changeListener;
    }

    @Override
    public boolean isItemValid(int slot, ItemStack stack) {
        return !this.outputSlots.contains(slot);
    }

    @Override
    protected void onContentsChanged(int slot) {
        this.changeListener.run();
    }

    public boolean isOutputSlot(int slot) {
        return this.outputSlots.contains(slot);
    }
}
