package dk.mekbits.bluemapworldscan.addon;

import de.bluecolored.bluemap.api.BlueMapAPI;

/**
 * Lets one copy of the addon start per BlueMap, also when the jar is in two folders and each has its
 * own classloader. A Bukkit {@code /reload} loads a new BlueMap API class, so the addon starts again.
 */
public final class SingleStart {

    // Never change it: copies of different releases have to see each other.
    private static final String KEY = "dk.mekbits.bluemapworldscan.startedFor";

    private SingleStart() {
    }

    /** Whether the caller is the first to start for the running BlueMap. */
    public static boolean claim() {
        String blueMap = Integer.toHexString(System.identityHashCode(BlueMapAPI.class));
        return !blueMap.equals(System.setProperty(KEY, blueMap));
    }
}
