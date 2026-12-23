package dk.mekbits.bluemapworldscan;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;

import dk.mekbits.bluemapworldscan.addon.SingleStart;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class WorldScanAddonTest {

    @AfterEach
    void releaseTheClaim() {
        System.clearProperty("dk.mekbits.bluemapworldscan.startedFor");
    }

    @Test
    void aSecondCopyDoesNotStart(@TempDir Path folder) {
        SingleStart.claim();

        assertNull(WorldScanAddon.start(folder));
    }

    @Test
    void theVersionIsTheOneTheBuildWrote() {
        String version = WorldScanAddon.version();

        assertTrue(version.matches("\\d+\\.\\d+\\.\\d+"), version);
    }
}
