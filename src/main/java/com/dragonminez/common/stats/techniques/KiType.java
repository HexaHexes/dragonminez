package com.dragonminez.common.stats.techniques;

/**
 * The ki-technique delivery shapes (issue HexaHexes/dragonminez#111). Extracted
 * from {@code KiAttackData} (whose class closure carries the stats tree) so the
 * config layer can type its technique sections without importing the stats
 * package - the config/stats cycle breaks on this constant surface.
 */
public enum KiType {
	SMALL_BALL, MEDIUM_BALL, GIANT_BALL, WAVE, LASER, BEAM, DISK, EXPLOSION, SHIELD, BARRAGE, AREA
}
