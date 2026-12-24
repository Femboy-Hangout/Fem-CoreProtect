# AGENTS.md — FemboyMC Fork Guidelines for FemCoreProtect

This repository (`Femboy-Hangout/FemCoreProtect`) is the **FemboyMC** fork of CoreProtect. Keep fork-specific changes minimal and cleanly isolated so upstream `PlayPro/CoreProtect` syncs stay conflict-free.

## 1. Scoreboards & Tablist — Use bTAB (`TAB` / `TAB-Bridge`) Only
- **NEVER** add custom Bukkit/Paper player sidebar scoreboards (`Bukkit.getScoreboardManager().newScoreboard`, `player.setScoreboard(...)`, `DisplaySlot.SIDEBAR` / `BELOW_NAME` / `PLAYER_LIST`), custom tablist headers/footers (`player.sendPlayerListHeaderAndFooter(...)`), custom player tablist names (`player.playerListName(...)`), or custom player nametag teams.
- FemboyMC uses **bTAB** (NEZNAMY's `TAB` + `VelocityScoreboardAPI` on Velocity with `TAB-Bridge` + `PlaceholderAPI` on backend servers) as the single source of truth for all scoreboards and tablist formatting.
- Any scoreboard or tablist data added by fork features **MUST** go through **PlaceholderAPI** placeholders (or optional `me.neznamy.tab.api.TabAPI`, never shaded) so bTAB renders it centrally.

## 2. Build, Tests & Releases
- **Java:** JDK 25 (`mvn -B clean verify -Dcoreprotect.testSourceDirectory=src/ciTest/java -DfailIfNoTests=true`).
- **Minecraft Version Check:** Keep `ConfigHandler.LATEST_VERSION` compatible with FemboyMC's target Paper builds (`26.4.1+`) and keep `VersionCheckSmokeTest` passing.
- **Releases:** `.github/workflows/release.yml` automatically builds and publishes `FemCoreProtect-<version>.jar` to GitHub Releases whenever `<version>` in `pom.xml` changes on `master` (or when a release/tag is published).
