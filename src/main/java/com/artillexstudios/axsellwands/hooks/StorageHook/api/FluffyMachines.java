package com.artillexstudios.axsellwands.hooks.StorageHook.api;

import com.artillexstudios.axsellwands.hooks.StorageHook.StorageIntegrationManager.StorageType;
import com.artillexstudios.axsellwands.utils.ReflectionUtils;
import com.artillexstudios.axsellwands.utils.slimefun.BlockMenu;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Method;

import static com.artillexstudios.axsellwands.hooks.StorageHook.StorageIntegrationManager.*;

public class FluffyMachines implements StorageHook {

    public final int[] OUTPUT_SLOTS = {24,25};

    @Override
    public boolean isStorage(Block block) {
        return getBarrel(block) != null;
    }

    @Override
    public ItemStack getContents(Block block) {
        Barrel barrel = getBarrel(block);
        if (barrel == null) return null;
        ItemStack stored = barrel.getStoredItem(block);
        if (stored == null) return null;
        BlockMenu menu = getBlockMenu(block);
        if (menu == null) return null;
        int amount = barrel.getStored(block);

        for (int slot : OUTPUT_SLOTS) {
            ItemStack item = menu.getItemInSlot(slot);
            if (isSimilar(item, stored)) {
                amount += item.getAmount();
            }
        }

        return new ItemStack(stored.getType(), amount);
    }

    @Override
    public StorageType getType(Block block) {
        return isStorage(block) ? StorageType.BARREL : StorageType.NONE;
    }

    @Override
    public void emptyStorage(Block block) {
        BlockMenu menu = getBlockMenu(block);
        if (menu == null) return;
        Barrel barrel = getBarrel(block);
        if (barrel == null) return;
        barrel.setStored(block, 0);

        emptyExcess(menu);
        barrel.updateHologram(block, null, "&cEmpty");
    }

    @Override
    public int @Nullable [] getOutputSlots() {
        return OUTPUT_SLOTS;
    }

    @Nullable
    private Barrel getBarrel(Block block){
        Object slimefunItem = getSlimefunItem(block);
        if (!isBarrel(slimefunItem)) return null;

        return new Barrel(getSlimefunItem(block));
    }

    private boolean isBarrel(Object slimefunItem) {
        if (slimefunItem == null) return false;
        String className = slimefunItem.getClass().getSimpleName();

        if (className.equals("Barrel")) return true;
        return className.equals("MiniBarrel");
    }

    // "reimpl" the barrel class
    public static class Barrel {

        Object barrel;

        public Barrel(Object barrel) {
            this.barrel = barrel;
        }

        public int getStored(Block block) {
            Object amount = invoke("getStored", block);
            return amount == null ? 0 : (int) amount;
        }

        public ItemStack getStoredItem(Block block) {
            return (ItemStack) invoke("getStoredItem", block);
        }

        public void setStored(Block block, int amount) {
            invoke("setStored", block, amount);
        }

        public void updateHologram(Block block, String top, String bottom) {
            invoke("updateHologram", block, top, bottom);
        }

        private Object invoke(String method, Object... args) {
            try {
                return ReflectionUtils.simpleInvoke(barrel.getClass(), barrel, method, false, args);
//                Class<?> storage = this.barrel.getClass();
//
//                for (Method name : storage.getMethods()) {
//                    if (name.getName().equals(method) &&
//                            name.getParameterTypes().length == args.length
//                    ) {
//                        return name.invoke(barrel, args);
//                    }
//                }
            } catch (Throwable ignored) {}
            return null;
        }
    }
}
