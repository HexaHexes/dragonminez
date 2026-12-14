package com.dragonminez.common.stats.techniques;

import java.util.List;

/**
 * The predefined technique ID lists (issue HexaHexes/dragonminez#111).
 *
 * <p>Extracted from {@code PredefinedTechniques} (whose class closure carries
 * the technique data registries) so the config layer can validate its technique
 * IDs without importing the stats tree - the config/stats cycle breaks on this
 * constant surface. {@code PredefinedTechniques} re-exposes the lists for its
 * in-package callers.
 */
public final class TechniqueIds {

	public static final List<String> STRIKE_IDS = List.of(
			"meteor",
			"dragon_fist",
			"deadly_dance_vegetto",
			"deadly_dance",
			"kaioken_attack",
			"wolf_fang",
			"oozaru_fist",
			"super_god_fist",
			"oozaru_slam",
			"gum_punch",
			"blue_hurricane",
			"dimensional_punch",
			"dimensional_sword_attack",
			"spirit_breaking_cannon",
			"grab",
			"shining_sword_attack",
			"combo_meteor",
			"meteor_burst",
			"mystic_ball",
			"darkness_eye_beam",
			"death_chaser",
			"android_combo",
			"beam_sword_slash",
			"perfect_rush",
			"spirit_breaker"
	);

	public static final List<String> EVASION_IDS = List.of(
			"taiyoken",
			"rage_scream",
			"afterimage",
			"sleep_recovery",
			"dimensional_teleport",
			"candy_beam",
			"gum_bind"
	);

	private TechniqueIds() {
	}
}
