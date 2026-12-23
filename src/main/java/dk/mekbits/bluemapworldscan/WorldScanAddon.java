package dk.mekbits.bluemapworldscan;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Objects;

import dk.mekbits.bluemapworldscan.addon.AddonLifecycle;
import dk.mekbits.bluemapworldscan.addon.SingleStart;
import dk.mekbits.bluemapworldscan.config.AddonFolder;
import dk.mekbits.bluemapworldscan.util.Log;
import org.jetbrains.annotations.Nullable;

/**
 * Entrypoint that BlueMap loads from {@code bluemap.addon.json} for a jar in {@code packs/}, and the
 * Fabric mod's entrypoint. Starting the addon only registers for BlueMap's enable and disable events,
 * and for the end of the JVM, where a running scan is stopped.
 *
 * <p>It must not refer to a plugin or mod loader class: the BlueMap CLI has none of their APIs.
 */
public final class WorldScanAddon implements Runnable {

    @Override
    public void run() {
        // BlueMap's addon classloader also sees mods/ and plugins/, so this class can be the copy from there.
        AddonFolder.besidePacks(jar()).ifPresentOrElse(WorldScanAddon::start, () -> Log.info(
                "this jar is not in packs/; the copy in mods or plugins runs the addon"));
    }

    /** The Fabric and NeoForge start: BlueMap's mods keep their config in {@code config/bluemap}. */
    public static void startAsMod() {
        start(AddonFolder.in(Path.of("config", "bluemap")));
    }

    /**
     * Starts the addon with its files in {@code folder}.
     *
     * @return the started addon, or {@code null} when another copy of it runs already
     */
    static @Nullable AddonLifecycle start(Path folder) {
        if (!SingleStart.claim()) {
            Log.warn("another copy of this addon already runs; keep only one bluemap-worldscan jar");
            return null;
        }
        AddonLifecycle lifecycle = new AddonLifecycle(folder, version());
        lifecycle.register();
        Runtime.getRuntime().addShutdownHook(new Thread(lifecycle::cancelScan, "bluemap-worldscan-shutdown"));
        return lifecycle;
    }

    // A resource in this package: Fabric mods share a classloader, and have no package version.
    static String version() {
        try (InputStream in = Objects.requireNonNull(WorldScanAddon.class.getResourceAsStream("version.txt"),
                "version.txt is missing from the jar")) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8).strip();
        } catch (IOException e) {
            throw new UncheckedIOException("cannot read the addon's version", e);
        }
    }

    private static URI jar() {
        try {
            return WorldScanAddon.class.getProtectionDomain().getCodeSource().getLocation().toURI();
        } catch (URISyntaxException | RuntimeException e) {
            throw new IllegalStateException("cannot find the jar the addon was loaded from", e);
        }
    }
}
