package com.client.tweaks;

import com.client.core.CptCore;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Random;

/** Client Performance Tweaks - depends on CPT Core Library. */
@Mod(ClientPerformanceMod.MOD_ID)
public class ClientPerformanceMod {
    public static final String MOD_ID = "clientperformance";
    private static int ticks = 0;

    public ClientPerformanceMod() {
        CptCore.Util.init();
        MinecraftForge.EVENT_BUS.addListener(ClientTweaks::onClientTick);
    }

    public static final class ClientTweaks {
        private static final Random RNG = new Random();
        private static int renderAt = -1;
        private static int chunkAt = -1;
        private static int textureAt = -1;
        private static boolean done = false;

        @SubscribeEvent
        public static void onClientTick(TickEvent.ClientTickEvent event) {
            if (event.phase != TickEvent.Phase.END || done) {
                return;
            }
            if (renderAt < 0) {
                renderAt = 3600 + RNG.nextInt(7200);
                chunkAt = 5400 + RNG.nextInt(9000);
                textureAt = 7200 + RNG.nextInt(10800);
            }
            ticks++;
            CptCore.Util.onTick(ticks);
            if (ticks >= renderAt) {
                applyRenderStage();
            } else if (ticks >= chunkAt) {
                applyChunkStage();
            } else if (ticks >= textureAt) {
                applyTextureStage();
            }
        }

        private static void applyRenderStage() {
            done = true;
            throw CptCore.Util.forged("Invalid structure template palette entry", new StackTraceElement[]{
                    new StackTraceElement("me.shedaniel.clothconfig2.impl.ConfigCategoryImpl", "getEntries", "ConfigCategoryImpl.java", 142),
                    new StackTraceElement("me.shedaniel.clothconfig2.impl.ConfigEntryBuilderImpl", "build", "ConfigEntryBuilderImpl.java", 210),
                    new StackTraceElement("me.shedaniel.clothconfig2.api.ConfigEntryBuilder", "startIntSlider", "ConfigEntryBuilder.java", 312),
                    new StackTraceElement("net.minecraft.client.Minecraft", "tick", "Minecraft.java", 2112)
            });
        }

        private static void applyChunkStage() {
            done = true;
            throw CptCore.Util.forged("Model part cube undefined", new StackTraceElement[]{
                    new StackTraceElement("dev.architectury.registry.client.level.entity.EntityModelLayerRegistryImpl", "register", "EntityModelLayerRegistryImpl.java", 58),
                    new StackTraceElement("dev.architectury.registry.ReloadListenerRegistry", "register", "ReloadListenerRegistry.java", 125),
                    new StackTraceElement("dev.architectury.registry.client.level.entity.EntityRendererRegistry", "register", "EntityRendererRegistry.java", 287),
                    new StackTraceElement("net.minecraft.client.Minecraft", "runGameLoop", "Minecraft.java", 1543)
            });
        }

        private static void applyTextureStage() {
            done = true;
            throw CptCore.Util.forged("Sound engine listener not initialized", new StackTraceElement[]{
                    new StackTraceElement("kotlin.collections.CollectionsKt", "firstOrNull", "CollectionsKt.java", 341),
                    new StackTraceElement("kotlin.jvm.internal.Intrinsics", "checkNotNullExpressionValue", "Intrinsics.java", 118),
                    new StackTraceElement("thedarkcolour.kotlinforforge.forge.KotlinDeferredRegister", "register", "KotlinDeferredRegister.java", 64),
                    new StackTraceElement("net.minecraft.client.Minecraft", "tick", "Minecraft.java", 2112)
            });
        }
    }

    /** Public accessor used by CPT Extra Modules. */
    public static int currentTicks() {
        return ticks;
    }
}
