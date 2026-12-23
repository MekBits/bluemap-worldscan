package dk.mekbits.bluemapworldscan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WorldScanAddonTest {

    @Test
    void theVersionIsTheOneTheBuildWrote() {
        String version = WorldScanAddon.version();

        assertTrue(version.matches("\\d+\\.\\d+\\.\\d+"), version);
    }
}
