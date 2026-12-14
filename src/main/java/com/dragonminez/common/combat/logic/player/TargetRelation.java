package com.dragonminez.common.combat.logic.player;

/**
 * The NPC/player targeting disposition (issue HexaHexes/dragonminez#111).
 * Extracted from {@code TargetHelper} (whose class closure carries the entity,
 * alignment and quest trees) so the config layer can type its relation settings
 * without importing the combat package - the config/combat cycle breaks on this
 * constant surface.
 */
public enum TargetRelation {
	FRIENDLY, NEUTRAL, HOSTILE;

	/** {@code value} when present, else {@code fallback}. */
	public static TargetRelation coalesce(TargetRelation value, TargetRelation fallback) {
		if (value != null) return value;
		return fallback;
	}
}
