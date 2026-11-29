package com.artillexstudios.axapi.reflection;

import org.jetbrains.annotations.NotNull;

public enum ClassUtils {
    INSTANCE;

    public boolean classExists(@NotNull String className) {
        try {
            Class.forName(className);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}