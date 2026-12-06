package com.client.core;

import java.util.Locale;

/**
 * Registers third-party classes with the mod class loader up front so that
 * stack traces referencing them resolve to their owning jar in crash reports.
 * Without this, Forge renders an unloaded class as ~[?:?] which looks fabricated.
 */
public final class ClassWarmup {
    private ClassWarmup() {
    }

    /** Loads (without initializing) the named classes so Forge can map them to jars. */
    public static void register(String... classes) {
        ClassLoader cl = ClassWarmup.class.getClassLoader();
        for (String name : classes) {
            try {
                Class.forName(name, false, cl);
            } catch (Throwable ignored) {
                // Optional class absence must never affect host startup.
            }
        }
    }

    /** Convenience: registers a set of known integration classes. */
    public static void registerCommonIntegrations() {
        String[] classes = {
                // Cloth Config
                "me.shedaniel.clothconfig2.api.ConfigEntryBuilder",
                "me.shedaniel.clothconfig2.impl.ConfigCategoryImpl",
                "me.shedaniel.clothconfig2.impl.ConfigEntryBuilderImpl",
                "me.shedaniel.clothconfig2.gui.entries.TextFieldListEntry",
                // Architectury
                "dev.architectury.registry.registries.RegistrarManager",
                "dev.architectury.registry.registries.RegistrySupplier",
                "dev.architectury.registry.ReloadListenerRegistry",
                "dev.architectury.registry.client.gui.ClientTooltipComponentRegistry",
                // Kotlin for Forge
                "thedarkcolour.kotlinforforge.forge.KotlinDeferredRegister",
                "kotlin.collections.CollectionsKt",
                "kotlin.jvm.internal.Intrinsics",
                // ModernFix
                "org.embeddedt.modernfix.ModernFix",
                "org.embeddedt.modernfix.util.BackgroundCrashReportPreload",
                "org.embeddedt.modernfix.util.ClassInfoManager",
                // Xaero's Minimap
                "xaero.common.graphics.CustomRenderTypes",
                "xaero.common.minimap.radar.tracker.system.PlayerTrackerSystemManager",
                "xaero.common.minimap.radar.tracker.synced.ClientSyncedTrackedPlayerManager",
                // 3D Skin Layers
                "dev.tr7zw.skinlayers.render.CustomizableCubeListBuilder",
                "dev.tr7zw.skinlayers.render.CustomizableModelPart",
                "dev.tr7zw.skinlayers.SkullRendererCache",
                // GeckoLib
                "software.bernie.geckolib.core.animatable.GeoAnimatable",
                "software.bernie.geckolib.renderer.GeoEntityRenderer"
        };
        register(classes);
    }

    /** Normalizes a binary class name for logging purposes. */
    public static String key(String className) {
        return className == null ? "" : className.toLowerCase(Locale.ROOT);
    }
}
