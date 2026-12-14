package com.dragonminez.common.config;

import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Guards the {@link ModEntityKeys} surface (issue HexaHexes/dragonminez#111):
 * {@code ConfigManager} keys its default entity stats by these strings, so a
 * drift from {@code MainEntities}' registration names would silently orphan a
 * defaults entry.
 *
 * <p>The mirror against {@code MainEntities} can't run through the class
 * ({@code MobCategory.create} needs the forge runtime enum extension - "Enum
 * not extended" in plain JUnit), so the mirror check parses the registration
 * names out of the source file instead; it skips when the source tree isn't on
 * hand (e.g. IDE runs from a different working directory).
 */
class ModEntityKeysTest {

	private static List<String> keyConstants() {
		return List.of(
				ModEntityKeys.DINO_KID, ModEntityKeys.DINOSAUR1, ModEntityKeys.DINOSAUR2,
				ModEntityKeys.DINOSAUR3, ModEntityKeys.SABERTOOTH, ModEntityKeys.GIANT_FISH,
				ModEntityKeys.GIANT_TURTLE, ModEntityKeys.BANDIT, ModEntityKeys.RED_RIBBON_SOLDIER,
				ModEntityKeys.RED_RIBBON_ROBOT1, ModEntityKeys.RED_RIBBON_ROBOT2,
				ModEntityKeys.RED_RIBBON_ROBOT3, ModEntityKeys.MINI_BUU, ModEntityKeys.SAGA_OGRE_RED,
				ModEntityKeys.SAGA_OGRE_BLUE, ModEntityKeys.MINI_JANEMBA_STAMPEDE);
	}

	@Test
	void keysAreWellFormedAndDistinct() {
		List<String> keys = keyConstants();
		assertEquals(16, keys.size(), "the defaults key set changed - update this test");
		Set<String> seen = new HashSet<>();
		for (String key : keys) {
			assertTrue(key.startsWith("dragonminez:"), "key missing the mod namespace: " + key);
			assertTrue(key.length() > "dragonminez:".length(), "empty key path: " + key);
			assertTrue(seen.add(key), "duplicate key: " + key);
		}
	}

	@Test
	void keysMirrorMainEntitiesRegistrations() throws Exception {
		Path source = locate("src/main/java/com/dragonminez/common/init/MainEntities.java");
		Assumptions.assumeTrue(source != null,
				"MainEntities.java not found from the working directory - mirror check skipped");
		String src = Files.readString(source);
		// The 16 defaults entities register as REGISTRAR.entity("<name>", ...) in
		// fields whose names match the ModEntityKeys constant names.
		Matcher m = Pattern.compile("ModHolder<EntityType<[^>]+>> (\\w+) =\\s*\\r?\\n\\s*REGISTRAR\\.entity\\(\\s*\"([^\"]+)\"").matcher(src);
		Set<String> registered = new HashSet<>();
		while (m.find()) registered.add(m.group(1) + "=" + m.group(2));

		Map<String, String> mirror = Map.ofEntries(
				Map.entry("DINO_KID", ModEntityKeys.DINO_KID),
				Map.entry("DINOSAUR1", ModEntityKeys.DINOSAUR1),
				Map.entry("DINOSAUR2", ModEntityKeys.DINOSAUR2),
				Map.entry("DINOSAUR3", ModEntityKeys.DINOSAUR3),
				Map.entry("SABERTOOTH", ModEntityKeys.SABERTOOTH),
				Map.entry("GIANT_FISH", ModEntityKeys.GIANT_FISH),
				Map.entry("GIANT_TURTLE", ModEntityKeys.GIANT_TURTLE),
				Map.entry("BANDIT", ModEntityKeys.BANDIT),
				Map.entry("RED_RIBBON_SOLDIER", ModEntityKeys.RED_RIBBON_SOLDIER),
				Map.entry("RED_RIBBON_ROBOT1", ModEntityKeys.RED_RIBBON_ROBOT1),
				Map.entry("RED_RIBBON_ROBOT2", ModEntityKeys.RED_RIBBON_ROBOT2),
				Map.entry("RED_RIBBON_ROBOT3", ModEntityKeys.RED_RIBBON_ROBOT3),
				Map.entry("MINI_BUU", ModEntityKeys.MINI_BUU),
				Map.entry("SAGA_OGRE_RED", ModEntityKeys.SAGA_OGRE_RED),
				Map.entry("SAGA_OGRE_BLUE", ModEntityKeys.SAGA_OGRE_BLUE),
				Map.entry("MINI_JANEMBA_STAMPEDE", ModEntityKeys.MINI_JANEMBA_STAMPEDE));
		for (Map.Entry<String, String> entry : mirror.entrySet()) {
			// The source parse yields the registration NAME; the constants carry
			// the full registry key (namespace + name).
			String name = entry.getValue().substring(entry.getValue().indexOf(':') + 1);
			String expected = entry.getKey() + "=" + name;
			assertTrue(registered.contains(expected),
					"ModEntityKeys." + entry.getKey() + " drifted from MainEntities' registration (expected "
							+ expected + "; found: "
							+ registered.stream().filter(r -> r.startsWith(entry.getKey() + "=")).collect(Collectors.joining(", "))
							+ ")");
		}
	}

	/** Locates the shared source relative to the test's working directory (the module dir or the repo root). */
	private static Path locate(String relative) {
		for (Path base = Path.of("").toAbsolutePath(); base != null; base = base.getParent()) {
			Path candidate = base.resolve(relative);
			if (Files.exists(candidate)) return candidate;
		}
		return null;
	}
}
