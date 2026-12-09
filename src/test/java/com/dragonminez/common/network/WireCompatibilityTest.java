package com.dragonminez.common.network;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Keeps this fork connectable by an official DragonMineZ client.
 *
 * <p>Forge's channel handshake compares {@link NetworkHandler#protocolVersion()} for exact
 * equality in both directions, and that string embeds a hash of every compiled class under
 * {@code com.dragonminez.common.network} - so a handler-only change (a rate limit, a bounds
 * check) is enough to make an official client refuse the connection, even though the wire
 * format did not move at all.
 *
 * <p>{@link NetworkFingerprint} therefore pins the official value, and this class pins the
 * thing that actually defines the wire format: the packet set and the order in which
 * {@code NetworkHandler.register()} assigns their IDs. Packet IDs are registration indices,
 * so an added, removed or reordered packet is a protocol break even when every encoder is
 * untouched.
 */
class WireCompatibilityTest {

	/**
	 * The repo root. The tests read real source-tree files (the network handler, the
	 * baseline, the loader metadata), and the Stonecutter tree runs the test JVM with the
	 * node's project directory ({@code versions/<node>}) as the working directory - so
	 * root-relative paths are anchored by walking up to the owner of settings.gradle.kts.
	 */
	private static final Path REPO_ROOT = findRepoRoot();

	private static Path findRepoRoot() {
		for (Path dir = Path.of("").toAbsolutePath(); dir != null; dir = dir.getParent()) {
			if (Files.exists(dir.resolve("settings.gradle.kts"))) return dir;
		}
		throw new IllegalStateException("Repo root not found: no settings.gradle.kts above "
				+ Path.of("").toAbsolutePath());
	}

	private static final Path HANDLER = REPO_ROOT.resolve(Path.of("src", "main", "java", "com", "dragonminez", "common", "network", "NetworkHandler.java"));
	private static final Path BASELINE = REPO_ROOT.resolve(Path.of("src", "test", "resources", "compat", "wire-baseline.txt"));
	private static final Path MODS_TOML = REPO_ROOT.resolve(Path.of("src", "main", "templates", "forge", "META-INF", "mods.toml"));

	private static final Pattern PACKET = Pattern.compile(
			"PacketTable\\.messageBuilder\\((\\w+)\\.class,\\s*id\\(\\),\\s*PacketTable\\.Direction\\.(\\w+)\\)");

	@Test
	void packetSetAndOrderStillMatchTheOfficialBuild() throws IOException {
		List<String> current = registeredPackets(Files.readString(HANDLER));
		assertFalse(current.isEmpty(), "no packets parsed from NetworkHandler - the extractor is stale");

		List<String> baseline = Files.readAllLines(BASELINE).stream()
				.map(String::trim)
				.filter(line -> !line.isEmpty() && !line.startsWith("#"))
				.toList();

		assertEquals(baseline, current, """
				The packet set or its registration order diverged from the official 2.2.1 build.
				Packet IDs are registration indices, so any add/remove/reorder makes an official
				client decode the wrong type. If this is deliberate, official compatibility is being
				dropped knowingly: bump NetworkHandler.NETWORK_REVISION, recompute
				NetworkFingerprint.OFFICIAL_2_2_1, and update
				src/test/resources/compat/wire-baseline.txt in the same commit.""");
	}

	@Test
	void protocolVersionStillCarriesTheOfficialFingerprint() {
		// Both sides compare this string exactly; a live class-hash here silently refuses
		// every official client the moment any network class changes.
		assertEquals(NetworkFingerprint.OFFICIAL_2_2_1, NetworkFingerprint.get());
	}

	@Test
	void handshakeStillRequiresMatchingVersions() throws IOException {
		String toml = Files.readString(MODS_TOML);
		assertTrue(toml.contains("displayTest = \"MATCH_VERSION\""),
				"displayTest must stay MATCH_VERSION; skipping version checks would hide a mismatch instead of catching it");
		assertTrue(toml.contains("version=\"${mod_version}\""),
				"the shipped version must come from gradle.properties so client and server read the same value");
	}

	private static List<String> registeredPackets(String source) {
		List<String> packets = new ArrayList<>();
		Matcher matcher = PACKET.matcher(source);
		while (matcher.find()) {
			// The loader-neutral table renamed the direction constants (TO_SERVER/TO_CLIENT);
			// the wire direction they map to is unchanged, so normalize back to the official
			// names the baseline pins.
			String direction = matcher.group(2)
					.replace("TO_SERVER", "PLAY_TO_SERVER")
					.replace("TO_CLIENT", "PLAY_TO_CLIENT");
			packets.add(packets.size() + "|" + matcher.group(1) + "|" + direction);
		}
		return packets;
	}
}
