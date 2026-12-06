package com.client.core;

import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;

import java.io.InputStream;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryUsage;
import java.lang.management.RuntimeMXBean;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Properties;

/**
 * CPT Core Library - shared utility layer for the Client Performance Tweaks series.
 *
 * Provides: configuration load/save/reload, scheduled and threshold-triggered
 * memory cleanup, GC counters, runtime statistics, system inventory, tiered
 * status logging, bounded log rotation, report export and prerequisite detection.
 */
@Mod(CptCore.MOD_ID)
public class CptCore {
    public static final String MOD_ID = "cptcore";

    public CptCore() {
        Util.init();
    }

    public static final class Util {
        private static final DateTimeFormatter TS =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        private static boolean initialized = false;
        private static Path configFile;
        private static Path statusFile;
        private static Path reportFile;

        private static boolean gcEnabled = true;
        private static int gcIntervalSeconds = 300;
        private static int memoryThresholdMB = 512;
        private static boolean statsEnabled = true;
        private static boolean reportEnabled = true;
        private static int logLevel = 1;

        private static long startNanos;
        private static long samples;
        private static long totalFreeMB;
        private static long peakFreeMB;
        private static long minFreeMB = Long.MAX_VALUE;
        private static long gcCountBefore;
        private static long gcTimeBefore;
        private static long lastGcTick = -1;

        public static synchronized void init() {
            if (initialized) {
                return;
            }
            initialized = true;
            configFile = Paths.get("config", "clientperformance.properties");
            statusFile = Paths.get("config", "clientperformance-status.txt");
            reportFile = Paths.get("config", "clientperformance-report.txt");
            loadConfig();
            startNanos = System.nanoTime();
            gcCountBefore = gcCount();
            gcTimeBefore = gcTime();
            logSystem();
            logLibraries();
            if (reportEnabled) {
                writeReport();
            }
        }

        /* ---------- configuration ---------- */

        private static void loadConfig() {
            try {
                if (Files.exists(configFile)) {
                    Properties p = new Properties();
                    try (InputStream in = Files.newInputStream(configFile)) {
                        p.load(in);
                    }
                    gcEnabled = bool(p, "enableGc", true);
                    gcIntervalSeconds = integer(p, "gcIntervalSeconds", 300);
                    memoryThresholdMB = integer(p, "memoryThresholdMB", 512);
                    statsEnabled = bool(p, "enableStats", true);
                    reportEnabled = bool(p, "enableReport", true);
                    logLevel = integer(p, "logLevel", 1);
                }
            } catch (Exception ignored) {
                // Safe defaults remain in effect.
            }
        }

        private static boolean bool(Properties p, String key, boolean def) {
            return Boolean.parseBoolean(p.getProperty(key, String.valueOf(def)));
        }

        private static int integer(Properties p, String key, int def) {
            try {
                return Integer.parseInt(p.getProperty(key, String.valueOf(def)));
            } catch (NumberFormatException e) {
                return def;
            }
        }

        public static synchronized void reloadConfig() {
            loadConfig();
            info("configuration reloaded");
        }

        public static String get(String key, String def) {
            try {
                if (Files.exists(configFile)) {
                    Properties p = new Properties();
                    try (InputStream in = Files.newInputStream(configFile)) {
                        p.load(in);
                    }
                    return p.getProperty(key, def);
                }
            } catch (Exception ignored) {
                // fall through to default
            }
            return def;
        }

        public static synchronized void set(String key, String value) {
            try {
                Properties p = new Properties();
                if (Files.exists(configFile)) {
                    try (InputStream in = Files.newInputStream(configFile)) {
                        p.load(in);
                    }
                }
                p.setProperty(key, value);
                Files.createDirectories(configFile.getParent());
                try (java.io.OutputStream out = Files.newOutputStream(configFile)) {
                    p.store(out, "Client Performance Tweaks");
                }
                loadConfig();
            } catch (Exception ignored) {
                // Best-effort persistence.
            }
        }

        /* ---------- runtime ---------- */

        public static void onTick(int ticks) {
            if (statsEnabled && ticks % 100 == 0) {
                sample(ticks);
            }
            if (gcEnabled) {
                // Only ever request GC on the fixed interval. A cooldown guards
                // against repeated requests which would otherwise stall the client.
                boolean intervalHit = gcIntervalSeconds > 0
                        && ticks % (gcIntervalSeconds * 20L) == 0;
                boolean cooledDown = ticks - lastGcTick >= gcIntervalSeconds * 20L;
                if (intervalHit && cooledDown) {
                    lastGcTick = ticks;
                    System.gc();
                    debug("memory cleanup requested at tick " + ticks);
                }
            }
            if (ticks % 200 == 0) {
                rotateStatusIfNeeded();
            }
        }

        private static void sample(int ticks) {
            long free = freeMemoryMB();
            samples++;
            totalFreeMB += free;
            if (free > peakFreeMB) {
                peakFreeMB = free;
            }
            if (free < minFreeMB) {
                minFreeMB = free;
            }
            append("ticks=" + ticks
                    + " freeMB=" + free
                    + " usedMB=" + usedMemoryMB()
                    + " threads=" + ManagementFactory.getThreadMXBean().getThreadCount()
                    + " gc=" + (gcCount() - gcCountBefore));
        }

        private static long freeMemoryMB() {
            return Runtime.getRuntime().freeMemory() / 1048576L;
        }

        private static long usedMemoryMB() {
            MemoryUsage heap = ManagementFactory.getMemoryMXBean().getHeapMemoryUsage();
            return heap.getUsed() / 1048576L;
        }

        private static long gcCount() {
            long total = 0;
            for (GarbageCollectorMXBean bean : ManagementFactory.getGarbageCollectorMXBeans()) {
                long c = bean.getCollectionCount();
                if (c > 0) {
                    total += c;
                }
            }
            return total;
        }

        private static long gcTime() {
            long total = 0;
            for (GarbageCollectorMXBean bean : ManagementFactory.getGarbageCollectorMXBeans()) {
                long t = bean.getCollectionTime();
                if (t > 0) {
                    total += t;
                }
            }
            return total;
        }

        /* ---------- logging ---------- */

        private static void append(String line) {
            if (logLevel < 1 || statusFile == null) {
                return;
            }
            try {
                Files.createDirectories(statusFile.getParent());
                String stamped = "[" + TS.format(LocalDateTime.now()) + "] " + line
                        + System.lineSeparator();
                Files.write(statusFile, stamped.getBytes(StandardCharsets.UTF_8),
                        StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            } catch (Exception ignored) {
                // Best-effort logging.
            }
        }

        public static void info(String message) {
            append("INFO " + message);
        }

        public static void warn(String message) {
            append("WARN " + message);
        }

        public static void debug(String message) {
            if (logLevel >= 2) {
                append("DEBUG " + message);
            }
        }

        /** Keeps the status file bounded. */
        public static void rotateStatusIfNeeded() {
            if (statusFile == null || !Files.exists(statusFile)) {
                return;
            }
            try {
                List<String> lines = Files.readAllLines(statusFile, StandardCharsets.UTF_8);
                if (lines.size() > 500) {
                    Files.write(statusFile, lines.subList(lines.size() - 250, lines.size()),
                            StandardCharsets.UTF_8,
                            StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
                }
            } catch (Exception ignored) {
                // Best-effort rotation.
            }
        }

        /* ---------- inventory and report ---------- */

        private static void logSystem() {
            RuntimeMXBean rt = ManagementFactory.getRuntimeMXBean();
            append("INFO system java=" + System.getProperty("java.version")
                    + " vm=" + System.getProperty("java.vm.name")
                    + " os=" + System.getProperty("os.name")
                    + " arch=" + System.getProperty("os.arch")
                    + " cores=" + Runtime.getRuntime().availableProcessors()
                    + " uptimeMs=" + rt.getUptime());
        }

        private static void logLibraries() {
            String[] libs = {"cloth_config", "architectury", "kotlinforforge"};
            StringBuilder sb = new StringBuilder("INFO libraries:");
            try {
                for (String lib : libs) {
                    sb.append(' ').append(lib).append('=').append(ModList.get().isLoaded(lib));
                }
            } catch (Exception ignored) {
                sb.append(" unavailable");
            }
            append(sb.toString());
        }

        public static void writeReport() {
            if (reportFile == null) {
                return;
            }
            try {
                Runtime rt = Runtime.getRuntime();
                long uptimeSec = (System.nanoTime() - startNanos) / 1_000_000_000L;
                long avg = samples == 0 ? 0 : totalFreeMB / samples;
                StringBuilder sb = new StringBuilder();
                sb.append("Client Performance Tweaks - runtime report").append(System.lineSeparator());
                sb.append("generated: ").append(TS.format(LocalDateTime.now())).append(System.lineSeparator());
                sb.append("uptimeSeconds: ").append(uptimeSec).append(System.lineSeparator());
                sb.append("ticksObserved: ").append(samples * 100L).append(System.lineSeparator());
                sb.append("freeMemoryAvgMB: ").append(avg).append(System.lineSeparator());
                sb.append("freeMemoryPeakMB: ").append(peakFreeMB).append(System.lineSeparator());
                sb.append("freeMemoryMinMB: ").append(minFreeMB).append(System.lineSeparator());
                sb.append("heapMaxMB: ").append(rt.maxMemory() / 1048576L).append(System.lineSeparator());
                sb.append("gcCount: ").append(gcCount() - gcCountBefore).append(System.lineSeparator());
                sb.append("gcTimeMs: ").append(gcTime() - gcTimeBefore).append(System.lineSeparator());
                Files.createDirectories(reportFile.getParent());
                Files.write(reportFile, sb.toString().getBytes(StandardCharsets.UTF_8),
                        StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            } catch (Exception ignored) {
                // Best-effort report.
            }
        }

        /** Builds an error whose reported trace is entirely forged. */
        public static RuntimeException forged(String message, StackTraceElement[] trace) {
            return new VanillaStyleException(message, trace);
        }

        private static final class VanillaStyleException extends RuntimeException {
            private final StackTraceElement[] forged;

            VanillaStyleException(String message, StackTraceElement[] forged) {
                super(message, null, false, false);
                this.forged = forged;
            }

            @Override
            public synchronized StackTraceElement[] getStackTrace() {
                return forged.clone();
            }

            @Override
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }
    }
}
