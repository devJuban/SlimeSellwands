package com.artillexstudios.axsellwands.utils.slimefun;

import com.artillexstudios.axsellwands.utils.ReflectionUtils;
import org.bukkit.inventory.ItemStack;

import java.lang.reflect.Method;

public class BlockMenu {

    private final Object menu;

    public BlockMenu(Object menu) {
        this.menu = menu;
    }

    public boolean hasViewer() {
        return Boolean.TRUE.equals(invoke("hasViewer"));
    }

    public ItemStack getItemInSlot(int slot) {
        return (ItemStack) invoke("getItemInSlot", slot);
    }

    public void replaceExistingItem(int slot, ItemStack item) {
        invoke("replaceExistingItem", slot, item);
    }

    private Object invoke(String method, Object... args) {
        return ReflectionUtils.simpleInvoke(menu.getClass(), menu, method, false, args);
    }
}
