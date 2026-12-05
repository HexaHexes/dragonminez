# Repo rules — dragonminez

Repo-specific rules and notes. The org-wide `AGENTS.md` beside this file is maintained in
[`neoforge-mod-template`](https://github.com/HexaHexes/neoforge-mod-template) and pulled in
verbatim — never hand-edit it. Everything in this file is this repo's own and is edited freely;
keep it aligned with the org rules rather than restating them.

**Repo:** `HexaHexes/dragonminez` · **Mod ID:** `dragonminez` · **Branch:** `forge-1.20.1` (the loader line; this is the default branch - no `main`)
**Platform:** Minecraft 1.20.1 / Forge 47.4.10 / JDK 17 · **Jar:** the shippable jar is the no-classifier `jarJar` output (bundles MariaDB + HikariCP); the plain `jar` carries a `-slim` classifier.

Unofficial 1.20.1 fork of DragonMineZ, a Dragon Ball progression mod (races, stats,
transformations, skills, quests, dimensions, NPCs, raids) layered onto survival Minecraft.
Upstream stopped updating 1.20 except for critical fixes and is building 3.0, so this fork
carries 1.20.1 for a modpack and for compatibility work.

**Permission and attribution (binding terms from the DragonMineZ team, Discord 2026-12):**
- This is an **unofficial fork**. Every public surface says so: repo description, README
  disclaimer, release notes. The official repo is
  https://github.com/DragonMineZ/dragonminez and links to it stay visible.
- Permission covers 1.20.1 use (modpack) until the DragonMineZ 3.0 release. Revisit before
  further releases if upstream revokes it or 3.0 ships.
- Preserve upstream credits and license: never strip upstream authorship from files, READMEs
  or the changelog.

**Dependencies**
- Required: Forge, GeckoLib, TerraBlender, Curios (all `mandatory=true` in `mods.toml`).
- Optional seams, all reflective and fail-open with a single log line: Better Combat
  (`BetterCombatCompat`), Enhanced Equipment Display (`EnhancedEquipmentDisplayCompat`),
  WorldGuard/WorldEdit (`WorldGuardCompat`), Cosmetic Armor. JEI integrates at runtime.
- Incompatible by design: Legendary Tooltips, Epic Fight — the entry class throws at startup.
- Dev-only test pins live in `build.gradle.kts` (Weapon Levelling, Apotheosis, compasses);
  client-only dev mods are deliberately excluded from `runServer`/`runData` graphs because some
  mixin into vanilla codecs and would poison generated JSON.

**Build and test**
- Wrapper from the repo root, PowerShell on Windows:
  `.\gradlew.bat build` (compiles, runs datagen, runs JUnit), `runClient` / `runServer`
  (working dir `run/`), `runData` (writes `src/generated/resources/`, working dir `run-data/`).
- This line has no GameTests: `./gradlew build` is the AGENTS.md verification path. Never claim
  the build passed unless it passed this session. On `run/` file-lock errors, kill stale `java`
  processes and retry.
- `org.gradle.offline=false`; dependency changes resolve normally.

**Unit tests (standing rule):** every change to this fork ships JUnit tests for the change *and
the code around it*. Tests live under `src/test/java` mirroring the package under test, prefer
the pure layer (attributes, config POJOs, codecs, parent-chain merges) so they run without
`Bootstrap`, and the suite must never go vacuous — CI fails a zero-test run. Client-render and
server-tick rules cannot be proven headless; their honest scope is "build green + the user's
in-game check" (AGENTS.md) and the PR says so instead of overclaiming.

**Gotchas**
- Packet ids in `NetworkHandler.register()` are assigned by registration order: append new
  packets at the end, never reorder or insert mid-list.
- `StatsData` groups come as a set: constructor, `save()`, `load()`, `copyFrom()` and the sync
  packet change together. NBT key names are the save contract for all three storage backends
  (vanilla NBT is always on; JSON/DATABASE are a second, authoritative store; never log
  credentials; never block the server thread on DB/filesystem work).
- `configVersion` is a semver string; outdated or corrupt configs move to
  `config/dragonminez/oldBackup/<path>` and regenerate against baselines in
  `resources/data/dragonminez/previousConfigs/`. Unknown user races/forms are preserved.
- Quest files under `<world>/dragonminez/` carry `defaultsVersion` and are upgraded in place by
  `QuestUpgrader` (three-way merge). Preserve saga filename ordering (`01_...json`) and
  translation-key titles. Server sync of quests/configs: `/dmzreload [all|config|story|wishes]`.
- Per-tick logic is split: `server/events/players/TickHandler` ticks `Cooldowns` once per tick;
  `StatsEvents` handles the rest. Stat/form/race math reads `ConfigManager` live — no caching.
- Source layout under `com.dragonminez`: `client` (render/GUI/flight), `common` (config,
  registries, stats, network, quests, combat, compat), `server` (commands, worldgen, events),
  `mixin` (every mixin needs its Java class plus a `dragonminez.mixins.json` entry).
- Registries: add content only through the deferred-register `Main*` classes, wire from
  `DMZCommon.init()`; registry names are frozen once worlds/saves/recipes/addons see them.
  JSON schema changes update parser, defaults, `configVersion` and sync packets together.
- Client-array mixins never load in CI. Any change there needs one `runClient` launch before
  release — full rules in `docs/mixin-rules.md`.
- `src/generated/resources` is datagen output wired as a resource source set; `build` re-runs
  `runData`, so commit regenerated output in the same PR as the provider change.
- Hand-authored datapack JSON under `src/main/resources/data/**` and JSON data living in
  `config/dragonminez/**` are both template-scope debt (AGENTS.md: data-driven, datagen-shipped).
  Migration issues track them; do not add new hand-authored content of either kind without one.
- The public seam for companion mods is `com.dragonminez.api.DMZCombat`. Feature mods consume
  that, never `com.dragonminez.common.*` internals. New API methods are added when a real
  feature needs them.

**Sanctioned exceptions (template divergence, deliberate)**
- **License stays GPL-3.0.** Upstream is GPL-3.0; the org LGPL-2.1 default would require
  relicensing every upstream contribution and is impossible. `NOTICE` states this.
- **Java package stays `com.dragonminez`.** Renaming to `org.bitwisemadness.*` would break
  mixin targets, save-data references and addon expectations for no player-visible gain.
- **Static gate deferred.** SpotBugs/Checkstyle/Spotless baseline clearing on ~235k lines of
  inherited code is repo-wide rework, tracked by the template-parity issue. Not wired until
  that baseline exists; never grow a suppression list to fake it.
- **GitHub Packages publishing deferred.** No `maven-publish` block yet; DMZ's
  `dev-jar-upload` and `release-publish` workflows are kept instead of the template's
  publish/curseforge/modrinth flows, which also lack their listing secrets.
- **`languages.yml` kept.** Not a template file, but it runs `scripts/check_lang.sh`, which
  nothing else covers. Branch filters in kept workflows point at `forge-1.20.1`.
- **Version-bump doctrine not adopted yet** (no `version-bump.yml`): `mod_version` still moves
  through DMZ's `release-prepare` flow. Adopting the template flow is a separate decision.

**Working agreements (migrated from upstream's CLAUDE.md / AI docs)**
- Make the smallest coherent change that solves the request. Backward compatibility is not
  assumed unless the change affects save data, player-editable JSON, configs or addons — when
  in doubt for those, ask.
- Before any change that could break older-version compatibility (config key renames, JSON
  schema fields, NBT save keys, packet registration order, registry names), flag the risk and
  wait for confirmation.
- Avoid destructive git operations; do not edit `build/`, `run/`, `run-data/`; do not commit
  unless asked. Stage changed tracked files before finishing unless told otherwise; never sweep
  unrelated dirty files into a commit.
- Work from the local repository first — repo files beat memory. State assumptions explicitly,
  cite concrete file references, and say clearly what could not be verified locally.
- Language JSON: validate with `scripts/check_lang.sh` (needs `jq`; CI runs it on pushes and
  PRs). Source locale is `assets/dragonminez/lang/en_us.json`; translations live in the
  repo-root `lang/` folder and are edited through PRs.

**Durable lessons (migrated from upstream's `AI/Memory.md`; add new ones here, newest first,
concise, with source and date)**
- Mixins merged into classes Better Combat also targets (`Player`, `LivingEntity`, `ItemStack`,
  `Minecraft`, `Gui`, `DebugRenderer`, `LocalPlayer`, `MultiPlayerGameMode`, ...) must carry the
  `dragonminez$` prefix; never `@Redirect` instructions inside `Player#attack` that Better
  Combat redirects. Check `BetterCombatCompat` before adding melee input hooks.
- `Cooldowns.tick()` runs in exactly one place (`TickHandler`); a second ticker halved every
  configured duration for nine months (2.1.x-2.2).
- Client code must not recompute server-only state (gravity zones, fly-ki): read the
  synced value (`ClientGravityState`, synced `StatsData`) or route through `DistExecutor`.
- Validate every C2S packet against server state — GUI conditions are not gates; cap decoded
  strings/collections, reject non-finite floats before clamping, throttle with
  `PacketRateLimiter`.
- Never cache framebuffer attachments by texture id (`RenderTarget.resize` reuses names on
  NVIDIA): re-attach raw framebuffers once per frame or effects vanish after a resize.
- `RenderType.clearRenderState()` leaves blending/depth-test off: restore pass state after
  flushing mid-pass, or later draws leak through walls.
- `LevelTickEvent` fires per loaded dimension: only advance state belonging to `event.level`
  there, or move global work to `ServerTickEvent`.
- Post shaders feeding the vanilla `blit` pass must write alpha `1.0`, or undrawn pixels turn
  into the clear color (black horizon).
- The beam clash meter is a shared deterministic simulation: tune feel in `BeamClash`
  constants, never send meter state over the network or score from the client's claim.
- Contiguous kill objectives track as one block (`QuestEvents.isKillObjectiveUnlocked`).

**Reference docs (migrated from `AI/*`, kept out of this file):**
- `docs/mixin-rules.md` — org mixin rules (pulled from the template).
- `docs/quest-addon-api.md` — addon objective/reward registry contract and FTB Quests compat
  design (upstream `AI/QuestAddonAPI.md`).
- `docs/skills.md` — how repeatable agent workflows are packaged for this repo (upstream
  `AI/Skills.md`).
