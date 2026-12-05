# Verification Checklist

This checklist tracks platform API dependencies, Mojang mappings, binary packaging, and runtime assumptions across modules (`:core`, `:paper`, `:fabric`).

## 1. Core Domain (`:core`)

- [x] **SQLite Schema Migration V4**
  - **What:** Migration adding `players.pardon_notice INTEGER NOT NULL DEFAULT 0`.
  - **Where:** `io.github.lifesmp.core.storage.SqliteSchemaMigrator`.
  - **Verification:** `SqliteRepositoryIntegrationTest` (`playerProfilePersistsPardonNotice`). Start a server on a database created by 1.0.0 and check the log for `Applied migration V4`.
- [x] **SQLite Schema Migration V3**
  - **What:** Migration adding `players.last_name TEXT` and index `idx_players_last_name`.
  - **Where:** `io.github.lifesmp.core.storage.SqliteSchemaMigrator`.
  - **Verification:** Verified by `SqliteRepositoryIntegrationTest` (`playersTablePersistsLastName`, `loadActiveDeadEntries`).
- [x] **Hexagonal Isolation**
  - **What:** Zero dependencies on Bukkit/Paper, Fabric, Minecraft, or Netty in `:core`.
  - **Where:** `core/build.gradle.kts`.
  - **Verification:** Verified by `./gradlew :core:compileJava`.

---

## 2. Paper Platform Adapter (`:paper`)

- [x] **Mojang Mappings via paperweight-userdev**
  - **What:** `paperweight-userdev` plugin version 1.7.4 with `MOJANG_PRODUCTION` reobfuscation configuration.
  - **Where:** `paper/build.gradle.kts:9`.
  - **Verification:** Verified by `./gradlew :paper:compileJava`, `./gradlew :paper:test`, and `./gradlew verifyJars`.
- [x] **HikariCP Relocation & Shading**
  - **What:** HikariCP relocated to `io.github.lifesmp.libs.hikari` to prevent runtime classpath conflicts with other plugins.
  - **Where:** `paper/build.gradle.kts:50`.
  - **Verification:** Verified by Gradle task `verifyJars`: confirms presence of relocated package and absence of un-relocated classes.
- [x] **sqlite-jdbc Un-relocated Packaging**
  - **What:** `org.sqlite` package preserved without relocation so native JNI libraries load correctly, with `META-INF/services/java.sql.Driver` registered.
  - **Where:** `paper/build.gradle.kts:52-63`.
  - **Verification:** Verified by Gradle task `verifyJars`: validates `META-INF/services/java.sql.Driver` contains `org.sqlite.JDBC`.

---

## 3. Fabric Platform Adapter (`:fabric`)

- [x] **Mojang Mappings with Loom Official Mappings**
  - **What:** `loom.officialMojangMappings()` for Minecraft 1.21.1.
  - **Where:** `fabric/build.gradle.kts:12`.
  - **Verification:** Verified by `./gradlew :fabric:compileJava`.
- [x] **Jar-in-Jar (JiJ) Bundling of HikariCP and sqlite-jdbc**
  - **What:** Dependencies included via `include(...)` in `fabric/build.gradle.kts`.
  - **Where:** `fabric/build.gradle.kts:18-19`.
  - **Verification:** Verified by Gradle task `verifyJars`: unpacks and checks nested jars in `dist/fabric/lifesmp-fabric-1.2.0.jar`.
- [x] **Minecraft 26.2 and 26.3 builds (`:fabric-26.2`, `:fabric-26.3`)**
  - **What:** The `:fabric` sources compiled against Minecraft 26.2 (Fabric API 0.161.0+26.2) and 26.3 (Fabric API 0.165.0+26.3) with Java 25, both from `fabric-26/build.gradle.kts`. API differences are in `McCompat` (`fabric/src/mc1_21_1/java`, `fabric/src/mc26_2/java`).
  - **Verification:** Verified by `./gradlew test` (all Fabric tests run against 1.21.1, 26.2 and 26.3) and `verifyJars`.
- [ ] **Real-server check on 26.3**
  - **What:** Start a Fabric 26.3 server with `lifesmp-fabric-26.3-<version>.jar` (and Paper 26.3 with the Paper jar), join, die until banned, and check TAB, `/life dead`, and player colors.
  - **Status:** Startup checked on Paper 26.3 build 236 and Fabric Loader (latest stable) with Fabric API 0.165.0+26.3 (Java 25): the plugin and the mod load, the V1-V4 migrations run and shutdown is clean, with no errors from Life SMP. Player joins, deaths and colors still need a live check.
- [ ] **Real-server check on 26.2**
  - **What:** Start Paper 26.2 and Fabric 26.2 servers with the jars, join, die until banned, and check TAB, `/life dead`, and player colors.
  - **Status:** Startup checked on Paper 26.2 build 134 and Fabric Loader 0.20.1 with Fabric API 0.161.0+26.2 (Java 25): the plugin and the mod load, all mixins apply, the V1-V4 migrations run, and the console commands `/life`, `/life pardon` and `/life reload` work, with no errors from Life SMP. Player joins, deaths and colors still need a live check.
- [ ] **Death bans in `/life dead`**
  - **Verification:** On Paper and Fabric, have one player lose their last life. From another client check that the eliminated player disappears from TAB and appears in `/life dead` with the remaining ban time. After `/life pardon`, the entry should disappear from the command output.

---

## 4. Localization

- [x] **Message bundles**
  - **What:** `core/src/main/resources/lifesmp/lang/{en,ru,fr,it,es}.properties`, loaded by `MessageBundle` with English as fallback for missing keys.
  - **Verification:** `MessageBundleTest` checks that every bundle has exactly the keys of `en.properties`; `verifyJars` checks that all five files are present in both jars.
- [ ] **Translations reviewed by native speakers**
  - **What:** French, Italian and Spanish texts have not yet been reviewed by native speakers.
  - **Verification:** Set `language` to each value, run `/life`, `/life help`, a gift, a death and a ban, and read the output in game.

---

## 5. Verification Commands

Run the full verification suite on a clean environment:
```bash
./gradlew clean dist test verifyJars
```
Expected output:
- All unit and integration tests pass (91/91).
- Both artifacts assembled and verified:
  - `dist/paper/lifesmp-1.2.0.jar`
  - `dist/fabric/lifesmp-fabric-1.2.0.jar`
