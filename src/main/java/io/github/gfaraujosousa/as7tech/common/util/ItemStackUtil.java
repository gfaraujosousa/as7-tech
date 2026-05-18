package io.github.gfaraujosousa.as7tech.common.util;

import net.minecraft.world.item.ItemStack;

public final class ItemStackUtil {
    public static boolean canMerge(ItemStack existingStack, ItemStack incomingStack) {
        return existingStack.isEmpty()
                || ItemStack.isSameItemSameComponents(existingStack, incomingStack)
                        && existingStack.getCount() + incomingStack.getCount() <= existingStack.getMaxStackSize();
    }

    private ItemStackUtil() {
    }
}
