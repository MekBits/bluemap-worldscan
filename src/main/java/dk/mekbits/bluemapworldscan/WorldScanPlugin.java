package dk.mekbits.bluemapworldscan;

import dk.mekbits.bluemapworldscan.addon.AddonLifecycle;
import dk.mekbits.bluemapworldscan.config.AddonFolder;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.Nullable;

/**
 * The Paper and Spigot plugin. It stops the addon itself: the server disables it before BlueMap and
 * closes its classloader before BlueMap calls the disable listeners.
 */
public final class WorldScanPlugin extends JavaPlugin {

    private @Nullable AddonLifecycle lifecycle;

    @Override
    public void onEnable() {
        lifecycle = WorldScanAddon.start(AddonFolder.in(getDataFolder().toPath().resolveSibling("BlueMap")));
    }

    @Override
    public void onDisable() {
        if (lifecycle != null) {
            lifecycle.stop();
        }
    }
}
