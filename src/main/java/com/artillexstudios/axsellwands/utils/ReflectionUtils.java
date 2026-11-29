package com.artillexstudios.axsellwands.utils;

import java.lang.reflect.Method;

public class ReflectionUtils {
    public static Object invoke(Class<?> clazz, Object invokeTo, String methodName, boolean declared, Object... args) {
        Method[] methods = declared ? clazz.getDeclaredMethods() : clazz.getMethods();

        try {
            for (Method method : methods) {
                if (!method.getName().equals(methodName)) continue;
                Class<?>[] types =  method.getParameterTypes();
                if (types.length != args.length) continue;

                boolean exit = false;
                for (int i = 0; i < types.length; i++) {
                    if (!types[i].isInstance(args[i])) {
                        exit = true;
                        break;
                    }
                }

                if (exit) continue;
                return method.invoke(invokeTo, args);
            }
        } catch (Exception ignored) {}
        return null;
    }

    public static Object simpleInvoke(Class<?> clazz, Object invokeTo, String methodName, boolean declared, Object... args) {
        Method[] methods = declared ? clazz.getDeclaredMethods() : clazz.getMethods();

        try {
            for (Method method : methods) {
                if (method.getName().equals(methodName) &&
                        method.getParameterTypes().length == args.length)
                {
                    return method.invoke(invokeTo, args);
                }
            }
        } catch (Exception ignored) {}
        return null;
    }

    public static Object invoke(Class<?> clazz, String methodName, Object... args) {
        return invoke(clazz, clazz, methodName, false, args);
    }

    public static Object invoke(Class<?> clazz, String methodName, boolean declared, Object... args) {
        return invoke(clazz, clazz, methodName, declared, args);
    }

    public static Object invoke(Class<?> clazz, Object invokeTo, String methodName, Object... args) {
        return invoke(clazz, invokeTo, methodName, false, args);
    }
}
