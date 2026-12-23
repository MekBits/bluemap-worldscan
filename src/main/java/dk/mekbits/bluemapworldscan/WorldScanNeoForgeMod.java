package dk.mekbits.bluemapworldscan;

import net.neoforged.fml.common.Mod;

/** The NeoForge mod. */
@Mod("bluemap_worldscan")
public final class WorldScanNeoForgeMod {

    public WorldScanNeoForgeMod() {
        WorldScanAddon.startAsMod();
    }
}
