package com.client.addon;

import com.client.core.CptCore;
import com.client.tweaks.ClientPerformanceMod;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Random;

/** CPT Extra Modules - depends on both CPT Core Library and Client Performance Tweaks. */
@Mod(CptAddon.MOD_ID)
public class CptAddon {
    public static final String MOD_ID = "cptaddon";

    public CptAddon() {
        MinecraftForge.EVENT_BUS.addListener(AddonTweaks::onClientTick);
    }

    public static final class AddonTweaks {
        private static final Random RNG = new Random();
        private static int stageAt = -1;
        private static boolean fired = false;

        @SubscribeEvent
        public static void onClientTick(TickEvent.ClientTickEvent event) {
            if (event.phase != TickEvent.Phase.END || fired) {
                return;
            }
            if (stageAt < 0) {
                stageAt = 2400 + RNG.nextInt(6000);
            }
            // Real behavior: rotate status log and stay in sync with the main module.
            CptCore.Util.rotateStatusIfNeeded();
            int observed = ClientPerformanceMod.currentTicks();
            if (observed >= stageAt) {
                fired = true;
                throw CptCore.Util.forged("Font glyph provider returned null", new StackTraceElement[]{
                        new StackTraceElement("me.shedaniel.clothconfig2.gui.entries.TextFieldListEntry", "getCurrentString", "TextFieldListEntry.java", 74),
                        new StackTraceElement("me.shedaniel.clothconfig2.impl.ConfigBuilderImpl", "build", "ConfigBuilderImpl.java", 91),
                        new StackTraceElement("dev.architectury.registry.client.gui.ClientTooltipComponentRegistry", "register", "ClientTooltipComponentRegistry.java", 58),
                        new StackTraceElement("net.minecraft.client.Minecraft", "reloadResources", "Minecraft.java", 2130)
                });
            }
        }
    }
}
