package dk.mekbits.bluemapworldscan.config;

import java.io.IOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import java.util.UUID;

import dk.mekbits.bluemapworldscan.util.Sha1;

/**
 * The folder the addon keeps its own files in: {@code bluemap-worldscan/} in BlueMap's config folder,
 * beside {@code packs/}, whose every file BlueMap treats as a resource pack. BlueMap's API offers no
 * folder for addons, so it is worked out from the jar in {@code packs/} or from the platform.
 *
 * <p>It holds {@code config.json}, the {@code reset} file, {@code scanner-id}, {@code state/} (the
 * scan state per world) and {@code client-jar/} (the Minecraft client jar the icons are made from).
 */
public final class AddonFolder {

    private static final String FOLDER_NAME = "bluemap-worldscan";
    private static final String RESET_FILE = "reset";
    private static final String SCANNER_ID_FILE = "scanner-id";
    private static final String STATE_FOLDER = "state";
    private static final String STATE_SUFFIX = ".nbt.gz";
    private static final String CLIENT_JAR_FOLDER = "client-jar";
    private static final int STATE_NAME_HEX_DIGITS = 16;

    private AddonFolder() {
    }

    /** The addon folder in BlueMap's config folder, as an absolute path. */
    public static Path in(Path blueMapConfig) {
        return blueMapConfig.resolve(FOLDER_NAME).toAbsolutePath();
    }

    /** The addon folder for a jar in {@code <bluemap config>/packs/}; empty for a jar anywhere else. */
    public static Optional<Path> besidePacks(URI jar) {
        if (!"file".equals(jar.getScheme())) {
            return Optional.empty();
        }
        Path packs = Path.of(jar).getParent();
        return packs != null && packs.endsWith("packs") ? Optional.of(in(packs.getParent())) : Optional.empty();
    }

    /**
     * The id that tells this installation's scanner from another one's in a layers manifest. It
     * is a random UUID written on first use.
     */
    public static String scannerId(Path folder) throws IOException {
        Path file = folder.resolve(SCANNER_ID_FILE);
        if (Files.isRegularFile(file)) {
            return Files.readString(file, StandardCharsets.UTF_8).strip();
        }
        String id = UUID.randomUUID().toString();
        Files.createDirectories(folder);
        Files.writeString(file, id + "\n", StandardCharsets.UTF_8);
        return id;
    }

    /** The scan state file of a world: {@code state/<first 16 hex of sha1(world id)>.nbt.gz}. */
    public static Path stateFile(Path folder, String worldId) {
        return folder.resolve(STATE_FOLDER).resolve(Sha1.hex(worldId).substring(0, STATE_NAME_HEX_DIGITS) + STATE_SUFFIX);
    }

    /** Where the Minecraft client jar is cached. */
    public static Path clientJarFolder(Path folder) {
        return folder.resolve(CLIENT_JAR_FOLDER);
    }

    /**
     * Carries out a requested reset: when the {@code reset} file exists, deletes it and the stored
     * scan states, so the next scan starts from zero.
     *
     * @return whether a reset was requested
     */
    public static boolean consumeReset(Path folder) throws IOException {
        Path reset = folder.resolve(RESET_FILE);
        if (!Files.exists(reset)) {
            return false;
        }
        Path states = folder.resolve(STATE_FOLDER);
        if (Files.isDirectory(states)) {
            try (DirectoryStream<Path> files = Files.newDirectoryStream(states)) {
                for (Path file : files) {
                    String name = file.getFileName().toString();
                    if (name.endsWith(STATE_SUFFIX) || name.endsWith(STATE_SUFFIX + ".tmp")) {
                        Files.delete(file);
                    }
                }
            }
        }
        Files.delete(reset);
        return true;
    }
}
