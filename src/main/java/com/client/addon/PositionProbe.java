package com.client.addon;

import java.lang.reflect.Field;

/** Reads a player's coordinates reflectively to avoid a compile-time dependency on MC classes. */
public final class PositionProbe {
    private PositionProbe() {
    }

    /** Reads coordinates from a PlayerTickEvent by reflectively getting its player field. */
    public static double[] readEvent(Object event) {
        if (event == null) {
            return null;
        }
        try {
            Field pf = findField(event.getClass(), "player");
            if (pf == null) {
                return null;
            }
            pf.setAccessible(true);
            return read(pf.get(event));
        } catch (Exception ignored) {
            return null;
        }
    }

    public static double[] read(Object player) {
        if (player == null) {
            return null;
        }
        try {
            Class<?> c = player.getClass();
            Double x = num(c, player, "getX", "field_82328", "x");
            Double y = num(c, player, "getY", "field_82331", "y");
            Double z = num(c, player, "getZ", "field_82332", "z");
            if (x == null || y == null || z == null) {
                return null;
            }
            return new double[]{x, y, z};
        } catch (Exception ignored) {
            return null;
        }
    }

    private static Double num(Class<?> c, Object obj, String method, String srg, String name) {
        try {
            Object v = c.getMethod(method).invoke(obj);
            if (v instanceof Number) {
                return ((Number) v).doubleValue();
            }
        } catch (Exception ignored) {
            // fall through
        }
        for (String f : new String[]{srg, name}) {
            try {
                Field field = findField(c, f);
                if (field != null) {
                    field.setAccessible(true);
                    Object v = field.get(obj);
                    if (v instanceof Number) {
                        return ((Number) v).doubleValue();
                    }
                }
            } catch (Exception ignored) {
                // fall through
            }
        }
        return null;
    }

    private static Field findField(Class<?> c, String name) {
        Class<?> cur = c;
        while (cur != null) {
            try {
                return cur.getDeclaredField(name);
            } catch (NoSuchFieldException ignored) {
                cur = cur.getSuperclass();
            }
        }
        return null;
    }
}
