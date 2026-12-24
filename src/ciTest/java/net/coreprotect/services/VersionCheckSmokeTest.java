package net.coreprotect.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.coreprotect.bukkit.BukkitAdapter;
import net.coreprotect.config.ConfigHandler;
import net.coreprotect.utility.AdapterRegistry;
import net.coreprotect.utility.MinecraftVersion;
import net.coreprotect.utility.VersionUtils;

class VersionCheckSmokeTest {

    @Test
    void buildMetadataHasValidVersionAndNonDevReleaseBranch() {
        assertTrue(BuildMetadata.isValid(), () -> "Invalid BuildMetadata: " + BuildMetadata.validationError());
        assertFalse(BuildMetadata.editionBranch().isEmpty(), "project.branch must be set so CoreProtect starts cleanly");
        assertFalse(VersionUtils.isBranch("dev"), "non-dev release branch is required so 25.0 DBs are not rejected as newer than 25.0-dev");
    }

    @Test
    void latestVersionAllowsPaper2641AndRejectsNewerVersions() {
        assertEquals("26.4.1", ConfigHandler.LATEST_VERSION);
        assertFalse(VersionUtils.newVersion(ConfigHandler.LATEST_VERSION, "26.4"));
        assertFalse(VersionUtils.newVersion(ConfigHandler.LATEST_VERSION, "26.4.1"));
        assertTrue(VersionUtils.newVersion(ConfigHandler.LATEST_VERSION, "26.4.2"));
        assertTrue(VersionUtils.newVersion(ConfigHandler.LATEST_VERSION, "26.5"));
    }

    @Test
    void adapterResolutionMapsPaper2641To264Adapter() {
        int adapterVersion = BukkitAdapter.getAdapterVersion(26, 4, 1);
        assertEquals(260401, adapterVersion);
        assertEquals(MinecraftVersion.of(26, 4, 1), MinecraftVersion.fromAdapterVersion(adapterVersion));
        assertTrue(MinecraftVersion.fromAdapterVersion(adapterVersion).atLeast(MinecraftVersion.of(26, 4)));

        AdapterRegistry<String> bukkitRegistry = AdapterRegistry.<String>builder(() -> "fallback")
                .register(MinecraftVersion.of(26, 4), () -> "v26_4")
                .register(MinecraftVersion.of(26, 3), () -> "v26_3")
                .build();
        assertEquals("v26_4", bukkitRegistry.resolve(adapterVersion));

        AdapterRegistry<String> paperRegistry = AdapterRegistry.<String>builder(() -> "fallback")
                .register(MinecraftVersion.of(26, 2), () -> "paper_v26_2")
                .register(MinecraftVersion.of(26, 1), () -> "paper_v26_1")
                .build();
        assertEquals("paper_v26_2", paperRegistry.resolve(adapterVersion));
    }
}
