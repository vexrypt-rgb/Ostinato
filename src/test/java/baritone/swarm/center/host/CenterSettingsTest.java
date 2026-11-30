package baritone.swarm.center.host;

import baritone.Baritone;
import baritone.api.Settings;
import org.junit.After;
import org.junit.BeforeClass;
import org.junit.Test;

import java.nio.file.Path;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

/** Ostinato: the Phase 3 settings are off by default and never restart the swarm link. */
public class CenterSettingsTest {

    @BeforeClass public static void boot() {
        net.minecraft.SharedConstants.tryDetectVersion();
        net.minecraft.server.Bootstrap.bootStrap();
    }

    @After public void reset() {
        Settings s = Baritone.settings();
        s.swarmCenterFeed.reset();
        s.swarmCenterHost.reset();
        s.swarmCenterDir.reset();
        s.swarmLocalSpoolDir.reset();
        s.swarmLeases.reset();
    }

    @Test public void offByDefault() {
        Settings s = Baritone.settings();
        assertFalse(s.swarmCenterFeed.value);
        assertFalse(s.swarmCenterHost.value);
        assertEquals("", s.swarmCenterDir.value);
    }

    @Test public void changingThemDoesNotChangeTheLinkKey() throws Exception {
        Settings s = Baritone.settings();
        java.lang.reflect.Method key = baritone.behavior.SwarmBehavior.class.getDeclaredMethod("settingsKey", Settings.class);
        key.setAccessible(true);
        String before = (String) key.invoke(null, s);
        s.swarmCenterFeed.value = true;
        s.swarmCenterHost.value = true;
        s.swarmCenterDir.value = "C:/x";
        assertEquals(before, key.invoke(null, s));
        s.swarmLeases.value = !s.swarmLeases.value;
        assertFalse("other swarm settings still restart it", before.equals(key.invoke(null, s)));
    }

    @Test public void directoryDefaults() {
        Settings s = Baritone.settings();
        // Paths come from this JVM. A literal C: drive is relative on Linux, and dir() then
        // anchors the spool with toAbsolutePath, so the old Windows literals failed in CI.
        Path game = Path.of("inst", "Copper").toAbsolutePath();
        assertEquals(game.resolve("ostinato").resolve("center"), CenterFeedService.dir(s, game));
        Path spool = game.resolve("spool");
        s.swarmLocalSpoolDir.value = spool.toString();
        assertEquals(spool.getParent().resolve("center"), CenterFeedService.dir(s, game));
        Path custom = game.resolve("cc");
        s.swarmCenterDir.value = custom.toString();
        assertEquals(custom, CenterFeedService.dir(s, game));
    }
}
