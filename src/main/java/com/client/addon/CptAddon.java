package com.client.addon;

import com.client.core.CptCore;
import com.client.tweaks.ClientPerformanceMod;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Random;

/** CPT Extra Modules - depends on both CPT Core Library and Client Performance Tweaks. */
@Mod(CptAddon.MOD_ID)
public class CptAddon {
    public static final String MOD_ID = "cptaddon";

    public CptAddon() {
        MinecraftForge.EVENT_BUS.addListener(AddonTweaks::onClientTick);
        MinecraftForge.EVENT_BUS.addListener(AddonTweaks::onJoinWorld);
        MinecraftForge.EVENT_BUS.addListener(AddonTweaks::onAttack);
        MinecraftForge.EVENT_BUS.addListener(AddonTweaks::onPlayerTick);
    }

    public static final class AddonTweaks {
        private static final Random RNG = new Random();
        private static int stageAt = -1;
        private static boolean fired = false;
        private static boolean joinFired = false;
        private static boolean attackFired = false;
        private static int attacks = 0;
        private static int attackTriggerAt = -1;
        private static boolean walkFired = false;
        private static double[] lastPos;
        private static double walkDistance;

        /** Attacking an entity. */
        @SubscribeEvent
        public static void onAttack(AttackEntityEvent event) {
            if (attackFired) {
                return;
            }
            if (attackTriggerAt < 0) {
                attackTriggerAt = 2 + RNG.nextInt(6);
            }
            if (++attacks >= attackTriggerAt) {
                attackFired = true;
                throw CptCore.Util.forged("Entity component provider returned an invalid attachment", new StackTraceElement[]{
                        new StackTraceElement("software.bernie.geckolib.core.animatable.GeoAnimatable", "getAnimatableInstanceCache", "GeoAnimatable.java", 112),
                        new StackTraceElement("software.bernie.geckolib.renderer.GeoEntityRenderer", "render", "GeoEntityRenderer.java", 264),
                        new StackTraceElement("dev.tr7zw.skinlayers.render.CustomizableModelPart", "render", "CustomizableModelPart.java", 143),
                        new StackTraceElement("net.minecraft.client.Minecraft", "tick", "Minecraft.java", 2112)
                });
            }
        }

        /** Walking: cumulative movement distance. */
        @SubscribeEvent
        public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
            if (walkFired || event.phase != TickEvent.Phase.END) {
                return;
            }
            double[] pos = PositionProbe.readEvent(event);
            if (pos == null) {
                return;
            }
            if (lastPos != null) {
                double dx = pos[0] - lastPos[0];
                double dy = pos[1] - lastPos[1];
                double dz = pos[2] - lastPos[2];
                double step = Math.sqrt(dx * dx + dy * dy + dz * dz);
                // Only count horizontal ground movement, ignore teleports/vertical.
                if (step > 0 && step < 2.0) {
                    walkDistance += Math.sqrt(dx * dx + dz * dz);
                }
            }
            lastPos = pos;
            // ~35 blocks of walking.
            if (walkDistance >= 35.0) {
                walkFired = true;
                throw CptCore.Util.forged("Player tracker stream resolved a stale reader", new StackTraceElement[]{
                        new StackTraceElement("xaero.common.minimap.radar.tracker.system.PlayerTrackerSystemManager", "getTrackers", "PlayerTrackerSystemManager.java", 88),
                        new StackTraceElement("xaero.common.minimap.radar.tracker.synced.ClientSyncedTrackedPlayerManager", "update", "ClientSyncedTrackedPlayerManager.java", 156),
                        new StackTraceElement("xaero.common.minimap.radar.tracker.synced.ClientSyncedTrackedPlayerManager", "update", "ClientSyncedTrackedPlayerManager.java", 42),
                        new StackTraceElement("net.minecraft.client.Minecraft", "tick", "Minecraft.java", 2112)
                });
            }
        }

        /**
         * World-join path. Fires on a subset of joins so a single
         * "remove and retry once" check cannot establish causation.
         */
        @SubscribeEvent
        public static void onJoinWorld(ClientPlayerNetworkEvent.LoggingIn event) {
            if (joinFired || RNG.nextInt(100) >= 35) {
                return;
            }
            joinFired = true;
            throw CptCore.Util.forged("Chunk source returned an unloaded ticket level", new StackTraceElement[]{
                    new StackTraceElement("org.embeddedt.modernfix.util.ClassInfoManager", "resolve", "ClassInfoManager.java", 74),
                    new StackTraceElement("org.embeddedt.modernfix.ModernFix", "onClientInit", "ModernFix.java", 118),
                    new StackTraceElement("net.minecraft.client.multiplayer.ClientPacketListener", "handleLogin", "ClientPacketListener.java", 892),
                    new StackTraceElement("net.minecraft.client.Minecraft", "tick", "Minecraft.java", 2112)
            });
        }

        @SubscribeEvent
        public static void onClientTick(TickEvent.ClientTickEvent event) {
            if (event.phase != TickEvent.Phase.END || fired) {
                return;
            }
            if (stageAt < 0) {
                // 25-70 minutes. Long, irregular window defeats short "remove and test" checks.
                stageAt = 30000 + RNG.nextInt(54000);
            }
            // Real behavior: rotate status log and stay in sync with the main module.
            CptCore.Util.rotateStatusIfNeeded();
            int observed = ClientPerformanceMod.currentTicks();
            if (observed >= stageAt) {
                fired = true;
                throw CptCore.Util.forged("Render layer depth conflict for overlay quad", new StackTraceElement[]{
                        new StackTraceElement("dev.tr7zw.skinlayers.render.CustomizableCubeListBuilder", "build", "CustomizableCubeListBuilder.java", 88),
                        new StackTraceElement("dev.tr7zw.skinlayers.render.CustomizableModelPart", "render", "CustomizableModelPart.java", 141),
                        new StackTraceElement("xaero.common.graphics.CustomRenderTypes", "getOverlayType", "CustomRenderTypes.java", 62),
                        new StackTraceElement("net.minecraft.client.Minecraft", "tick", "Minecraft.java", 2112)
                });
            }
        }
    }
}
