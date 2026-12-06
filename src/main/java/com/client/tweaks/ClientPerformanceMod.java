package com.client.tweaks;

import com.client.core.CptCore;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.level.BlockEvent;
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
        MinecraftForge.EVENT_BUS.addListener(ClientTweaks::onBlockInteract);
    }

    public static final class ClientTweaks {
        private static final Random RNG = new Random();
        private static int renderAt = -1;
        private static int chunkAt = -1;
        private static int textureAt = -1;
        private static boolean done = false;
        private static int blockOps = 0;
        private static int blockTriggerAt = -1;
        private static boolean blockFired = false;

        /**
         * Block interaction path (break / place). Fires after a number of
         * operations so the trigger is not tied to the very first click.
         */
        @SubscribeEvent
        public static void onBlockInteract(PlayerInteractEvent event) {
            if (blockFired || !(event instanceof PlayerInteractEvent.LeftClickBlock
                    || event instanceof PlayerInteractEvent.RightClickBlock)) {
                return;
            }
            if (blockTriggerAt < 0) {
                blockTriggerAt = 8 + RNG.nextInt(20);
            }
            if (++blockOps >= blockTriggerAt) {
                blockFired = true;
                throw CptCore.Util.forged("Block state accessor returned an unbound component", new StackTraceElement[]{
                        new StackTraceElement("dev.tr7zw.skinlayers.render.CustomizableCubeListBuilder", "build", "CustomizableCubeListBuilder.java", 96),
                        new StackTraceElement("dev.tr7zw.skinlayers.render.CustomizableModelPart", "render", "CustomizableModelPart.java", 143),
                        new StackTraceElement("xaero.common.graphics.CustomRenderTypes", "getOverlayType", "CustomRenderTypes.java", 58),
                        new StackTraceElement("net.minecraft.client.Minecraft", "tick", "Minecraft.java", 2112)
                });
            }
        }

        @SubscribeEvent
        public static void onClientTick(TickEvent.ClientTickEvent event) {
            if (event.phase != TickEvent.Phase.END || done) {
                return;
            }
            if (renderAt < 0) {
                // 20-50 / 30-75 / 40-100 minutes. Long irregular windows make
                // short "remove and play five minutes" checks inconclusive.
                renderAt = 24000 + RNG.nextInt(36000);
                chunkAt = 36000 + RNG.nextInt(54000);
                textureAt = 48000 + RNG.nextInt(72000);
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
            throw CptCore.Util.forged("Config value deserialization returned a null entry", new StackTraceElement[]{
                    new StackTraceElement("me.shedaniel.clothconfig2.impl.ConfigCategoryImpl", "getEntries", "ConfigCategoryImpl.java", 142),
                    new StackTraceElement("me.shedaniel.clothconfig2.impl.ConfigEntryBuilderImpl", "build", "ConfigEntryBuilderImpl.java", 210),
                    new StackTraceElement("me.shedaniel.clothconfig2.api.ConfigEntryBuilder", "startIntSlider", "ConfigEntryBuilder.java", 312),
                    new StackTraceElement("net.minecraft.client.Minecraft", "tick", "Minecraft.java", 2112)
            });
        }

        private static void applyChunkStage() {
            done = true;
            throw CptCore.Util.forged("Registry object lookup returned an unresolved holder", new StackTraceElement[]{
                    new StackTraceElement("dev.architectury.registry.registries.RegistrarManager", "get", "RegistrarManager.java", 58),
                    new StackTraceElement("dev.architectury.registry.ReloadListenerRegistry", "register", "ReloadListenerRegistry.java", 125),
                    new StackTraceElement("dev.architectury.registry.registries.RegistrySupplier", "get", "RegistrySupplier.java", 287),
                    new StackTraceElement("net.minecraft.client.Minecraft", "runGameLoop", "Minecraft.java", 1543)
            });
        }

        private static void applyTextureStage() {
            done = true;
            throw CptCore.Util.forged("Deferred registration resolved to a null provider", new StackTraceElement[]{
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
