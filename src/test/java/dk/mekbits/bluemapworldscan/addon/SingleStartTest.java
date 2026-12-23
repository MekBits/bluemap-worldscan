package dk.mekbits.bluemapworldscan.addon;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Set;

import de.bluecolored.bluemap.api.BlueMapAPI;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class SingleStartTest {

    /** Defines its own copy of the named classes, as the jar in a second folder does; the rest is shared. */
    private static final class Copy extends ClassLoader {
        private final Set<String> own;

        Copy(Class<?>... own) {
            super(SingleStartTest.class.getClassLoader());
            this.own = Set.of(Arrays.stream(own).map(Class::getName).toArray(String[]::new));
        }

        @Override
        protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
            if (!own.contains(name)) {
                return super.loadClass(name, resolve);
            }
            Class<?> loaded = findLoadedClass(name);
            if (loaded != null) {
                return loaded;
            }
            try (InputStream in = getParent().getResourceAsStream(name.replace('.', '/') + ".class")) {
                byte[] bytes = in.readAllBytes();
                return defineClass(name, bytes, 0, bytes.length);
            } catch (IOException e) {
                throw new ClassNotFoundException(name, e);
            }
        }

        boolean claim() throws ReflectiveOperationException {
            return (boolean) loadClass(SingleStart.class.getName()).getMethod("claim").invoke(null);
        }
    }

    @AfterEach
    void forgetTheStart() {
        System.clearProperty("dk.mekbits.bluemapworldscan.startedFor");
    }

    @Test
    void ofTwoCopiesThatShareOneBlueMapOnlyTheFirstStarts() throws ReflectiveOperationException {
        Copy first = new Copy(SingleStart.class);
        Copy second = new Copy(SingleStart.class);

        assertTrue(first.claim());
        assertFalse(second.claim());
    }

    @Test
    void aNewBlueMapStartsAgain() throws ReflectiveOperationException {
        Copy before = new Copy(SingleStart.class);
        Copy afterReload = new Copy(SingleStart.class, BlueMapAPI.class);

        assertTrue(before.claim());
        assertTrue(afterReload.claim());
    }
}
