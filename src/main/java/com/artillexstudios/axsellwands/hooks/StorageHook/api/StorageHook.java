package com.artillexstudios.axsellwands.hooks.StorageHook.api;

import com.artillexstudios.axsellwands.hooks.StorageHook.StorageIntegrationManager.StorageType;
import com.artillexstudios.axsellwands.utils.slimefun.BlockMenu;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface StorageHook {

    /**
     * Check is the block is a storage unit
     * @param block The block to check
     * @return If the given block is a valid storage unit
     */
    boolean isStorage(Block block);

    /**
     * Get the contents of the slimefun block
     * @param block The block to get the contents of
     * @return The contents of the given block
     */
    @Nullable ItemStack getContents(Block block);

    /**
     * Get the type of the block
     * @param block The block to check
     * @return The type of the block
     */
    StorageType getType(Block block);

    /**
     * Empty all the contents of the block
     * @param block The block to empty
     */
    void emptyStorage(Block block);

    /**
     * Get the output slots of the block
     * This method does not need to be implemented for the interface to work
     * @return The OUTPUT_SLOTS (if any given)
     */
    default int @Nullable [] getOutputSlots() {
        return null;
    }

    /**
     * If the two {@link ItemStack}s share the same Material
     * @param item The {@link ItemStack} to check against
     * @param other The {@link ItemStack} to check against
     * @return If the first ItemStack is the same as the second ItemStack
     */
    default boolean isSimilar(ItemStack item, ItemStack other) {
        return item != null && item.getType() == other.getType();
    }

    /**
     * Empty the excess from the given block
     * This method should not be implemented
     * @param menu The {@link BlockMenu} of the Block
     */
    default void emptyExcess(@NotNull BlockMenu menu) {
        int[] OUTPUT_SLOTS = this.getOutputSlots();
        if (OUTPUT_SLOTS == null) return;

        for (int slot : OUTPUT_SLOTS) {
            menu.replaceExistingItem(slot, null);
        }
    }
}
